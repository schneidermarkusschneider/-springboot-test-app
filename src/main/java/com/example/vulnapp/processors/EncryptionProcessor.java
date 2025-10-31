package com.example.vulnapp.processors;

import java.util.*;

public class EncryptionProcessor {
    public String prepareData(String data) {
        return data;
    }

    public String preprocessSensitiveData(String data, Map<String, Object> metadata) {
        if (metadata.containsKey("compress") && (boolean) metadata.get("compress")) {
            return data.replaceAll("\\s", "");
        }
        return data;
    }

    public Object finalizeStorage(String encryptedData, Map<String, Object> metadata) {
        Map<String, Object> result = new HashMap<>();
        result.put("stored", encryptedData);
        result.put("metadata", metadata);
        result.put("algorithm", "base64");
        return result;
    }
}
