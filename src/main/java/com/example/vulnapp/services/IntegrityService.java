package com.example.vulnapp.services;

import com.example.vulnapp.models.IntegrityModel;
import com.example.vulnapp.utils.SerializationHelper;
import com.example.vulnapp.processors.UpdateProcessor;
import com.example.vulnapp.validators.IntegrityValidator;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;
import java.util.Base64;
import javax.script.*;

@Service
public class IntegrityService {
    private final IntegrityModel integrityModel = new IntegrityModel();
    private final SerializationHelper serializationHelper = new SerializationHelper();
    private final UpdateProcessor updateProcessor = new UpdateProcessor();
    private final IntegrityValidator validator = new IntegrityValidator();

    public Object deserializeObject(String data) {
        try {
            String decoded = new String(Base64.getDecoder().decode(data));
            ScriptEngineManager manager = new ScriptEngineManager();
            ScriptEngine engine = manager.getEngineByName("JavaScript");
            Object obj = engine.eval(decoded);
            Map<String, Object> result = new HashMap<>();
            result.put("deserialized", String.valueOf(obj));
            return result;
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("error", e.getMessage());
            return result;
        }
    }

    public Object processSoftwareUpdate(String updateUrl, String checksum) {
        String validatedUrl = validator.validateUrl(updateUrl);
        String updateContent = updateProcessor.downloadUpdate(validatedUrl);
        return integrityModel.applyUpdate(updateContent, checksum);
    }

    public Object initiatePluginInstallation(Map<String, Object> pluginData) {
        Map<String, Object> validatedPlugin = validator.validatePluginData(pluginData);
        Map<String, Object> pluginSource = updateProcessor.fetchPluginSource(validatedPlugin);
        String processedCode = serializationHelper.processPluginCode(pluginSource);
        return integrityModel.installAndExecutePlugin(processedCode, validatedPlugin);
    }
}
