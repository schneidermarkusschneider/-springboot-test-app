package com.example.vulnapp.models;

import java.util.*;

public class ConfigModel {
    private Map<String, Object> settings;

    public ConfigModel() {
        settings = new HashMap<>();
        settings.put("app_name", "VulnApp");
        settings.put("version", "1.0.0");
        settings.put("secret_key", "super-secret-key-12345");
        settings.put("database_url", "postgresql://admin:password123@localhost/vulndb");
        settings.put("api_key", "sk-1234567890abcdef");
        settings.put("debug", true);
        settings.put("allowed_hosts", "*");
    }

    public Object getAllSettings() {
        return settings;
    }

    public Object getDebugInfo() {
        return settings;
    }
}
