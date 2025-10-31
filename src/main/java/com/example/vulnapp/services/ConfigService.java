package com.example.vulnapp.services;

import com.example.vulnapp.models.ConfigModel;
import com.example.vulnapp.utils.FileHelper;
import com.example.vulnapp.processors.BackupProcessor;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;

@Service
public class ConfigService {
    private final ConfigModel configModel = new ConfigModel();
    private final FileHelper fileHelper = new FileHelper();
    private final BackupProcessor backupProcessor = new BackupProcessor();

    public Object getConfiguration() {
        return configModel.getAllSettings();
    }

    public Object processDebugRequest(Map<String, String> params) {
        Object configData = configModel.getDebugInfo();
        Map<String, Object> result = new HashMap<>();
        result.put("config", configData);
        result.put("environment", System.getenv());
        result.put("params", params);
        return result;
    }

    public Object initiateBackupProcess(Map<String, Object> backupConfig) {
        Map<String, Object> validatedConfig = fileHelper.validatePath(backupConfig);
        Map<String, Object> preparedData = backupProcessor.prepareBackupData(validatedConfig);
        String filePath = fileHelper.constructBackupPath(preparedData);
        return backupProcessor.writeBackupFile(filePath, preparedData);
    }
}
