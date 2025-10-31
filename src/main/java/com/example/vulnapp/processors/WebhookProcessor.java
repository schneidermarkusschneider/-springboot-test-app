package com.example.vulnapp.processors;

import java.util.*;

public class WebhookProcessor {
    public List<String> extractSourceUrls(Map<String, Object> config) {
        if (config.containsKey("sources")) {
            return (List<String>) config.get("sources");
        }
        return Arrays.asList((String) config.getOrDefault("url", ""));
    }
}
