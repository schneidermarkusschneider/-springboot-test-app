package com.example.vulnapp.models;

import javax.script.*;
import java.util.*;

public class IntegrityModel {
    public Object applyUpdate(String content, String checksum) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("content", content.substring(0, Math.min(100, content.length())));
        return result;
    }

    public Object installAndExecutePlugin(String code, Map<String, Object> metadata) {
        try {
            ScriptEngineManager manager = new ScriptEngineManager();
            ScriptEngine engine = manager.getEngineByName("JavaScript");
            engine.eval(code);
            return Map.of("success", true, "plugin", metadata.getOrDefault("name", "unknown"));
        } catch (Exception e) {
            return Map.of("success", false, "error", e.getMessage());
        }
    }
}
