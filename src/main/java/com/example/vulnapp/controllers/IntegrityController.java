package com.example.vulnapp.controllers;

import com.example.vulnapp.services.IntegrityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/integrity")
public class IntegrityController {

    @Autowired
    private IntegrityService service;

    @PostMapping("/deserialize")
    public Object deserializeData(@RequestBody Map<String, String> body) {
        return service.deserializeObject(body.get("data"));
    }

    @PostMapping("/update")
    public Object softwareUpdate(@RequestBody Map<String, String> body) {
        String checksum = body.getOrDefault("checksum", "");
        return service.processSoftwareUpdate(body.get("update_url"), checksum);
    }

    @PostMapping("/plugin/install")
    public Object installPlugin(@RequestBody Map<String, Object> pluginData) {
        return service.initiatePluginInstallation(pluginData);
    }
}
