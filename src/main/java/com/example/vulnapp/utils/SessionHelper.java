package com.example.vulnapp.utils;

import java.util.*;

public class SessionHelper {
    private Map<String, Object> sessions = new HashMap<>();

    public String createSession(Object user, boolean rememberMe) {
        if (user != null) {
            Map<String, Object> userMap = (Map<String, Object>) user;
            String token = userMap.get("username") + "_" + System.currentTimeMillis();
            sessions.put(token, user);
            return token;
        }
        return null;
    }

    public Object finalizeMfaSession(boolean verificationResult, Map<String, Object> userInfo) {
        if (verificationResult) {
            String token = "mfa_" + userInfo.get("user_id") + "_" + System.currentTimeMillis();
            return Map.of("success", true, "token", token);
        }
        return Map.of("success", false);
    }
}
