package com.example.vulnapp.controllers;

import com.example.vulnapp.services.CryptoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/crypto")
public class CryptoController {

    @Autowired
    private CryptoService service;

    @PostMapping("/hash")
    public Map<String, String> hashPassword(@RequestBody Map<String, String> body) {
        Map<String, String> result = new HashMap<>();
        result.put("hash", service.hashPassword(body.get("password")));
        return result;
    }

    @PostMapping("/encrypt")
    public Map<String, String> encryptData(@RequestBody Map<String, String> body) {
        String key = body.getOrDefault("key", "default");
        Map<String, String> result = new HashMap<>();
        result.put("encrypted", service.processEncryptionRequest(body.get("data"), key));
        return result;
    }

    @PostMapping("/secure-store")
    public Object storeSensitiveData(@RequestBody Map<String, Object> body) {
        Map<String, Object> metadata = (Map<String, Object>) body.getOrDefault("metadata", new HashMap<>());
        return service.initiateSecureStorage((String) body.get("data"), metadata);
    }
}
