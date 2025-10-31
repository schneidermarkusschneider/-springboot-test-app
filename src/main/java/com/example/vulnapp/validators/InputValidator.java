package com.example.vulnapp.validators;

import java.util.*;

public class InputValidator {
    public Map<String, Object> validateOptions(Map<String, Object> options) {
        return options;
    }

    public Map<String, Object> validateReportParams(Map<String, Object> params) {
        if (!params.containsKey("type")) {
            params.put("type", "user_report");
        }
        return params;
    }
}
