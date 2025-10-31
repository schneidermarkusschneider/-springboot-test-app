package com.example.vulnapp.controllers;

import com.example.vulnapp.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/login")
    public Object login(@RequestBody Map<String, String> body) {
        return service.authenticateUser(body.get("username"), body.get("password"));
    }

    @PostMapping("/session")
    public Object createSession(@RequestBody Map<String, Object> body) {
        boolean rememberMe = (boolean) body.getOrDefault("remember_me", false);
        return service.processSessionCreation(body, rememberMe);
    }

    @PostMapping("/mfa/verify")
    public Object verifyMfa(@RequestBody Map<String, Object> verificationData) {
        return service.initiateMfaVerification(verificationData);
    }
}
