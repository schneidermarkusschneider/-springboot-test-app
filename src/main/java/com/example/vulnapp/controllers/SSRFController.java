package com.example.vulnapp.controllers;

import com.example.vulnapp.services.SSRFService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/ssrf")
public class SSRFController {

    @Autowired
    private SSRFService service;

    @PostMapping("/fetch")
    public Object fetchUrl(@RequestBody Map<String, String> body) {
        return service.fetchRemoteResource(body.get("url"));
    }

    @PostMapping("/webhook")
    public Object webhookCallback(@RequestBody Map<String, Object> body) {
        Map<String, Object> payload = (Map<String, Object>) body.getOrDefault("payload", new HashMap<>());
        return service.processWebhookRequest((String) body.get("webhook_url"), payload);
    }

    @PostMapping("/import")
    public Object importData(@RequestBody Map<String, Object> importConfig) {
        return service.initiateDataImport(importConfig);
    }
}
