package com.xxx.compliance.ai;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

@Component
public class AiComplianceAnalyzer {
    /**
     * 深度分析入口 - 固定使用 Pro 版本进行深度分析
     */
    public String analyzeContent(String content, String rule, String aiApiKey) {
        // 使用火山引擎默认地址
        String aiModelUrl = "https://ark.cn-beijing.volces.com/api/v3/chat/completions";

        // 构造深度分析的提示词
        String prompt = String.format("请根据以下规则分析内容。规则：%s。需要分析的内容：%s", rule, content);
        
        // 固定使用 Pro 版本进行深度分析
        String proEndpointId = "ep-20260127145658-8gnjv";
        return callRemoteChatApi(prompt, aiModelUrl, aiApiKey, proEndpointId);
    }
    
    /**
     * 深度分析入口（兼容旧版本）
     */
    public String analyzeContent(String content, String rule) {
        // 默认使用空API密钥（会被callRemoteChatApi中的默认值覆盖）
        return analyzeContent(content, rule, "");
    }

    /**
     * 自定义 AI 聊天问答入口 - 支持动态传入 endpointId
     */
    public String analyzeChatCustom(String message, String endpointId, String apiKey) {
        // 如果传入的 endpointId 为空，使用默认的 Lite 版本
        String targetId = (endpointId != null && !endpointId.trim().isEmpty()) 
                ? endpointId 
                : "ep-20260127145356-fhd8m";

        // 使用火山引擎默认地址
        String chatUrl = "https://ark.cn-beijing.volces.com/api/v3/chat/completions";

        return callRemoteChatApi(message, chatUrl, apiKey, targetId);
    }

    /**
     * AI 聊天问答入口
     */
    public String analyzeChat(String message, String aiModelUrl, String aiApiKey, String aiModelType) {
        // 如果传入的 URL 为空，使用火山引擎默认地址
        String chatUrl = (aiModelUrl != null && !aiModelUrl.trim().isEmpty()) 
                ? aiModelUrl 
                : "https://ark.cn-beijing.volces.com/api/v3/chat/completions";

        return callRemoteChatApi(message, chatUrl, aiApiKey, aiModelType);
    }

    /**
     * 核心调用方法：适配火山引擎 V3 协议
     */
    private String callRemoteChatApi(String message, String aiModelUrl, String aiApiKey, String aiModelType) {
        try {
            // 【自动补全逻辑】如果从数据库读到的是 "doubao" 或为空，强制修正为你的接入点 ID
            String modelEndpointId = aiModelType;
            if (modelEndpointId == null || modelEndpointId.trim().isEmpty() || "doubao".equals(modelEndpointId)) {
                modelEndpointId = "ep-20260118224517-sldw9";
            }

            System.out.println("--- AI API 调用开始 ---");
            System.out.println("目标 URL: " + aiModelUrl);
            System.out.println("使用模型 ID: " + modelEndpointId);

            URL url = new URL(aiModelUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setRequestProperty("Authorization", "Bearer " + (aiApiKey != null ? aiApiKey.trim() : ""));
            connection.setDoOutput(true);
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(15000);

            // 构造标准 OpenAI/火山引擎 格式请求体
            // 添加temperature和top_p参数，使用官方推荐值
            String jsonRequest = String.format(
                "{\"model\":\"%s\",\"messages\":[{\"role\":\"user\",\"content\":\"%s\"}],\"temperature\":0.6,\"top_p\":0.9}",
                modelEndpointId, escapeJson(message)
            );

            // 发送请求
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonRequest.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int statusCode = connection.getResponseCode();
            System.out.println("API响应状态码: " + statusCode);
            
            if (statusCode == 200) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }
                    
                    String jsonResponse = response.toString();
                    System.out.println("收到成功响应: " + jsonResponse);
                    
                    // 解析内容：提取 choices[0].message.content
                    return parseContentFromJson(jsonResponse);
                }
            } else {
                // 读取错误流
                try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8))) {
                    StringBuilder error = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        error.append(line);
                    }
                    String errorMessage = error.toString();
                    System.out.println("收到错误响应: " + errorMessage);
                    
                    // 优化错误提示
                    if (statusCode == 500) {
                        return "AI服务暂时不可用，请稍后重试或联系管理员。详细错误: " + errorMessage;
                    } else if (statusCode == 401) {
                        return "API密钥无效或已过期，请检查API密钥设置。";
                    } else if (statusCode == 403) {
                        return "权限不足，可能没有调用该模型的权限。";
                    } else {
                        return "AI服务返回错误 (状态码 " + statusCode + "): " + errorMessage;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "本地程序异常: " + e.getMessage();
        }
    }

    /**
     * 辅助方法：手动解析 JSON 中的 content 字段
     */
    private String parseContentFromJson(String json) {
        try {
            String key = "\"content\":\"";
            int start = json.indexOf(key);
            if (start != -1) {
                start += key.length();
                int end = json.indexOf("\"", start);
                if (end != -1) {
                    String content = json.substring(start, end);
                    // 简单处理 JSON 转义字符
                    return content.replace("\\n", "\n").replace("\\\"", "\"").replace("\\\\", "\\");
                }
            }
        } catch (Exception e) {
            return "解析内容失败: " + json;
        }
        return json;
    }

    /**
     * 辅助方法：生成分析报告
     */
    public String generateAnalysisReport(String content, String rule, String result, String aiApiKey) {
        StringBuilder report = new StringBuilder();
        report.append("=== AI分析报告 ===\n");
        report.append("分析内容：").append(content).append("\n");
        report.append("分析规则：").append(rule).append("\n");
        report.append("分析结果：").append(result).append("\n");
        report.append("AI分析建议：\n").append(analyzeContent(content, rule, aiApiKey)).append("\n");
        report.append("=== 报告结束 ===");
        return report.toString();
    }
    
    /**
     * 辅助方法：生成分析报告（兼容旧版本）
     */
    public String generateAnalysisReport(String content, String rule, String result) {
        // 默认使用空API密钥（会被callRemoteChatApi中的默认值覆盖）
        return generateAnalysisReport(content, rule, result, "");
    }

    private String escapeJson(String input) {
        if (input == null) return "";
        return input.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }
}