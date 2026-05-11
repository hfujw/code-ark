package com.xxx.compliance.controller;

import com.xxx.compliance.entity.SystemSettings;
import com.xxx.compliance.service.SystemSettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/settings")
public class SystemSettingsController {
    
    @Autowired
    private SystemSettingsService settingsService;
    
    @GetMapping
    public SystemSettings getSettings() {
        return settingsService.getCurrentSettings();
    }
    
    @PostMapping
    public void saveSettings(@RequestBody SystemSettings settings) {
        settingsService.saveSettings(settings);
    }
}
