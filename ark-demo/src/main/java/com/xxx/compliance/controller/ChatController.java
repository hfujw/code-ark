package com.xxx.compliance.controller;

import com.xxx.compliance.entity.ChatRecord;
import com.xxx.compliance.mapper.ChatRecordMapper;
import com.xxx.compliance.util.UserSessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chat")
public class ChatController {
    
    @Autowired
    private ChatRecordMapper chatRecordMapper;

    @GetMapping("/stats")
    public ChatStats getChatStats(HttpServletRequest request) {
        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            // 获取当前用户ID
            Long userId = getCurrentUserId(request);
            if (userId != null) {
                params.put("userId", userId);
            }
            List<ChatRecord> records = chatRecordMapper.selectAll(params);
            int total = records != null ? records.size() : 0;
            
            ChatStats stats = new ChatStats();
            stats.setTotalChats(total);
            stats.setTotalMessages(total);
            return stats;
        } catch (Exception e) {
            e.printStackTrace();
            return new ChatStats();
        }
    }
    
    @GetMapping("/records")
    public List<ChatRecord> getChatRecords(@RequestParam(required = false) String keyword, HttpServletRequest request) {
        try {
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("keyword", keyword);
            // 获取当前用户ID
            Long userId = getCurrentUserId(request);
            if (userId != null) {
                params.put("userId", userId);
            }
            List<ChatRecord> records = chatRecordMapper.selectAll(params);
            if (records == null) {
                return new ArrayList<>();
            }
            return records;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    @DeleteMapping("/records/{id}")
    public Map<String, String> deleteChatRecord(@PathVariable Long id, HttpServletRequest request) {
        // 实现对话记录删除
        Map<String, String> result = new HashMap<>();
        try {
            // 验证是否为当前用户的记录
            ChatRecord record = chatRecordMapper.selectById(id);
            Long userId = getCurrentUserId(request);
            if (record != null && userId != null && record.getUserId().equals(userId)) {
                chatRecordMapper.delete(id);
                result.put("status", "success");
                result.put("message", "删除成功");
            } else {
                result.put("status", "error");
                result.put("message", "无权限删除");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("status", "error");
            result.put("message", "删除失败");
        }
        return result;
    }
    
    @GetMapping("/detail/{id}")
    public ChatRecord getChatDetail(@PathVariable Long id, HttpServletRequest request) {
        // 验证是否为当前用户的记录
        ChatRecord record = chatRecordMapper.selectById(id);
        Long userId = getCurrentUserId(request);
        if (record != null && userId != null && record.getUserId().equals(userId)) {
            return record;
        }
        return null;
    }
    
    // 辅助方法：从Cookie中获取当前用户ID
    private Long getCurrentUserId(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("sessionId".equals(cookie.getName())) {
                    String sessionId = cookie.getValue();
                    if (UserSessionUtil.hasSession(sessionId)) {
                        return UserSessionUtil.getSession(sessionId).getId();
                    }
                }
            }
        }
        return null;
    }
    
    // 内部类，用于返回统计数据
    static class ChatStats {
        private int totalChats;
        private int totalMessages;
        
        // 构造函数、getter和setter
        public ChatStats() {
            this.totalChats = 0;
            this.totalMessages = 0;
        }
        
        public int getTotalChats() {
            return totalChats;
        }
        
        public void setTotalChats(int totalChats) {
            this.totalChats = totalChats;
        }
        
        public int getTotalMessages() {
            return totalMessages;
        }
        
        public void setTotalMessages(int totalMessages) {
            this.totalMessages = totalMessages;
        }
    }
}