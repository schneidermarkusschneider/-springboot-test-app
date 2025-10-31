package com.example.vulnapp.processors;

import java.util.*;

public class TokenProcessor {
    public String extractMfaCode(Map<String, Object> data) {
        return (String) data.getOrDefault("code", "");
    }

    public String validateCodeFormat(String code) {
        return String.valueOf(code);
    }
}
