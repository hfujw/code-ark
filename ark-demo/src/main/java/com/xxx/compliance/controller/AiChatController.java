package com.xxx.compliance.controller;

import com.xxx.compliance.ai.AiComplianceAnalyzer;
import com.xxx.compliance.entity.ChatRecord;
import com.xxx.compliance.entity.User;
import com.xxx.compliance.mapper.ChatRecordMapper;
import com.xxx.compliance.util.UserSessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;

@RestController
@RequestMapping("/ai")
public class AiChatController {
    
    @Autowired
    private AiComplianceAnalyzer aiComplianceAnalyzer;
    
    @Autowired
    private ChatRecordMapper chatRecordMapper;
    
    @PostMapping("/chat")
    public String chat(@RequestParam String message, @RequestParam(required = false) String modelId, HttpServletRequest request) {
        try {
            // 打印接收到的消息，用于调试
            System.out.println("AiChatController接收到的消息：" + message);
            System.out.println("AiChatController接收到的modelId：" + modelId);
            
            // 获取当前用户
            User user = getCurrentUser(request);
            
            // 构建AI模型配置（使用默认配置）
            String aiApiKey = "303dac43-9ee8-4d90-b31c-9687f39bc98d"; // 默认API密钥
            
            // 打印AI模型配置，用于调试
            System.out.println("AI API Key：已设置");
            System.out.println("使用的模型ID：" + (modelId != null ? modelId : "默认Lite模型"));
            
            // 调用AI分析器获取回答
            String answer = aiComplianceAnalyzer.analyzeChatCustom(message, modelId, aiApiKey);
            
            // 打印AI回答，用于调试
            System.out.println("AI回答：" + answer);
            
            // 保存对话记录到数据库
            ChatRecord record = new ChatRecord();
            if (user != null) {
                record.setUserId(user.getId());
            }
            record.setQuestion(message); // 问题
            record.setChatType("AI问答"); // 对话类型
            record.setAnswer(answer); // 回答
            
            // 设置使用的模型标签
            String usedModelLabel = "豆包-Lite (快速问答)"; // 默认Lite模型
            if ("ep-20260127145658-8gnjv".equals(modelId)) {
                usedModelLabel = "豆包-Pro (深度审计)";
            }
            record.setUsedModelLabel(usedModelLabel);
            
            record.setChatTime(new Date());
            if (user != null) {
                record.setOperator(user.getUsername());
            } else {
                record.setOperator("guest");
            }
            chatRecordMapper.insert(record);
            
            return answer;
        } catch (Exception e) {
            e.printStackTrace();
            return "抱歉，处理您的请求时出错了，请稍后再试。错误详情：" + e.getMessage();
        }
    }
    
    // 辅助方法：从Cookie中获取当前用户
    private User getCurrentUser(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("sessionId".equals(cookie.getName())) {
                    String sessionId = cookie.getValue();
                    if (UserSessionUtil.hasSession(sessionId)) {
                        return UserSessionUtil.getSession(sessionId);
                    }
                }
            }
        }
        return null;
    }
}
