package com.example.vulnapp.validators;

import java.util.*;

public class DataValidator {
    public String normalizeKey(String key) {
        return key != null && !key.isEmpty() ? key : "default";
    }

    public Map<String, Object> validateMetadata(Map<String, Object> metadata) {
        return metadata;
    }
}
