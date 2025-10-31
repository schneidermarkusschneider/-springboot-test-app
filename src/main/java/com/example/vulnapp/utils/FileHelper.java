package com.example.vulnapp.utils;

import java.util.*;

public class FileHelper {
    public Map<String, Object> validatePath(Map<String, Object> config) {
        return config;
    }

    public String constructBackupPath(Map<String, Object> data) {
        String backupDir = (String) data.getOrDefault("path", "/tmp/backups");
        String filename = (String) data.getOrDefault("filename", "backup.json");
        return backupDir + "/" + filename;
    }
}
