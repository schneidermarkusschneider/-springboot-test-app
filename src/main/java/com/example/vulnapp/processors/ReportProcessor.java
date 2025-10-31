package com.example.vulnapp.processors;

import java.util.*;

public class ReportProcessor {
    public String loadTemplate(Map<String, Object> params) {
        Map<String, String> templates = new HashMap<>();
        templates.put("user_report", "SELECT * FROM users WHERE role = :role");
        templates.put("custom", (String) params.getOrDefault("template", ""));

        String type = (String) params.getOrDefault("type", "user_report");
        return templates.get(type);
    }

    public Map<String, Object> buildQuery(String template, Map<String, Object> params) {
        String filterValue = (String) params.getOrDefault("filter", "");
        String sql;

        if ("custom".equals(params.get("type"))) {
            sql = template.replace(":filter", filterValue);
        } else {
            String role = (String) params.getOrDefault("role", "user");
            sql = "SELECT * FROM users WHERE role = '" + role + "' AND name LIKE '%" + filterValue + "%'";
        }

        Map<String, Object> result = new HashMap<>();
        result.put("sql", sql);
        result.put("params", params);
        return result;
    }
}
