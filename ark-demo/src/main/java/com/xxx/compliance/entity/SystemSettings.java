package com.xxx.compliance.entity;

import java.io.Serializable;

public class SystemSettings implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String aiModelType;
    private String aiModelUrl;
    private String aiApiKey;
    private String userName;
    private String userRole;
    
    // 默认构造函数
    public SystemSettings() {
    this.aiModelType = "";
    this.aiModelUrl = "";
    this.aiApiKey = "";
    }
    
    // 带参数的构造函数
    public SystemSettings(String aiModelType, String aiModelUrl, String aiApiKey, String userName, String userRole) {
        this.aiModelType = aiModelType;
        this.aiModelUrl = aiModelUrl;
        this.aiApiKey = aiApiKey;
        this.userName = userName;
        this.userRole = userRole;
    }
    
    // Getters and Setters
    public String getAiModelType() {
        return aiModelType;
    }
    
    public void setAiModelType(String aiModelType) {
        this.aiModelType = aiModelType;
    }
    
    public String getAiModelUrl() {
        return aiModelUrl;
    }
    
    public void setAiModelUrl(String aiModelUrl) {
        this.aiModelUrl = aiModelUrl;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public String getUserRole() {
        return userRole;
    }
    
    public String getAiApiKey() {
        return aiApiKey;
    }
    
    public void setAiApiKey(String aiApiKey) {
        this.aiApiKey = aiApiKey;
    }
    
    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }
}
