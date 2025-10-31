package com.example.vulnapp.processors;

import java.io.*;
import java.util.*;

public class BackupProcessor {
    public Map<String, Object> prepareBackupData(Map<String, Object> config) {
        return config;
    }

    public Object writeBackupFile(String filePath, Map<String, Object> data) {
        try {
            FileWriter writer = new FileWriter(filePath);
            writer.write(data.toString());
            writer.close();
            return Map.of("success", true, "path", filePath);
        } catch (IOException e) {
            return Map.of("success", false, "error", e.getMessage());
        }
    }
}
