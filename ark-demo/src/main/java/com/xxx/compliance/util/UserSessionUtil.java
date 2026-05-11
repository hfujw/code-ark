package com.xxx.compliance.util;

import com.xxx.compliance.entity.User;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class UserSessionUtil {
    private static final Map<String, User> sessionMap = new HashMap<>();
    
    // 生成会话ID
    public static String generateSessionId() {
        return UUID.randomUUID().toString().replace("-", "");
    }
    
    // 存储用户会话
    public static void setSession(String sessionId, User user) {
        sessionMap.put(sessionId, user);
    }
    
    // 获取用户会话
    public static User getSession(String sessionId) {
        return sessionMap.get(sessionId);
    }
    
    // 删除用户会话
    public static void removeSession(String sessionId) {
        sessionMap.remove(sessionId);
    }
    
    // 检查会话是否存在
    public static boolean hasSession(String sessionId) {
        return sessionMap.containsKey(sessionId);
    }
}
