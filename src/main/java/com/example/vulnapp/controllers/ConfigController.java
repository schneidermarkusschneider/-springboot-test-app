package com.example.vulnapp.controllers;

import com.example.vulnapp.services.ConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/config")
public class ConfigController {

    @Autowired
    private ConfigService service;

    @GetMapping("/settings")
    public Object getSettings() {
        return service.getConfiguration();
    }

    @GetMapping("/debug")
    public Object debugInfo(@RequestParam Map<String, String> params) {
        return service.processDebugRequest(params);
    }

    @PostMapping("/backup")
    public Object createBackup(@RequestBody Map<String, Object> backupConfig) {
        return service.initiateBackupProcess(backupConfig);
    }
}
