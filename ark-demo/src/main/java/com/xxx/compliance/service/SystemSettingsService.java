package com.xxx.compliance.service;

import com.xxx.compliance.entity.SystemSettings;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class SystemSettingsService {
    private static final String SETTINGS_FILE = "settings.dat";
    private final ConcurrentMap<String, Object> settingsCache = new ConcurrentHashMap<>();
    private SystemSettings currentSettings;
    
    public SystemSettingsService() {
        // 加载设置，如果文件不存在则使用默认设置
        currentSettings = loadSettings();
    }
    
    public SystemSettings getCurrentSettings() {
        return currentSettings;
    }
    
    public void saveSettings(SystemSettings settings) {
        currentSettings = settings;
        saveSettingsToFile(settings);
        // 更新缓存
        settingsCache.put("aiModelType", settings.getAiModelType());
        settingsCache.put("aiModelUrl", settings.getAiModelUrl());
        settingsCache.put("aiApiKey", settings.getAiApiKey());
        settingsCache.put("userName", settings.getUserName());
        settingsCache.put("userRole", settings.getUserRole());
    }
    
    public String getAiModelType() {
        return currentSettings.getAiModelType();
    }
    
    public String getAiModelUrl() {
        return currentSettings.getAiModelUrl();
    }
    
    public String getAiApiKey() {
        return currentSettings.getAiApiKey();
    }
    
    public String getUserName() {
        return currentSettings.getUserName();
    }
    
    public String getUserRole() {
        return currentSettings.getUserRole();
    }
    
    private SystemSettings loadSettings() {
        try (FileInputStream fis = new FileInputStream(SETTINGS_FILE);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (SystemSettings) ois.readObject();
        } catch (FileNotFoundException e) {
            // 如果文件不存在，返回默认设置
            return new SystemSettings();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new SystemSettings();
        }
    }
    
    private void saveSettingsToFile(SystemSettings settings) {
        try (FileOutputStream fos = new FileOutputStream(SETTINGS_FILE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(settings);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
