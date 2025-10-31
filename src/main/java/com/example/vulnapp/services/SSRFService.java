package com.example.vulnapp.services;

import com.example.vulnapp.models.RemoteModel;
import com.example.vulnapp.utils.URLHelper;
import com.example.vulnapp.processors.WebhookProcessor;
import com.example.vulnapp.validators.URLValidator;
import org.springframework.stereotype.Service;
import java.io.*;
import java.net.*;
import java.util.Map;
import java.util.HashMap;

@Service
public class SSRFService {
    private final RemoteModel remoteModel = new RemoteModel();
    private final URLHelper urlHelper = new URLHelper();
    private final WebhookProcessor webhookProcessor = new WebhookProcessor();
    private final URLValidator validator = new URLValidator();

    public Object fetchRemoteResource(String urlString) {
        try {
            URL url = new URL(urlString);
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            reader.close();

            Map<String, String> result = new HashMap<>();
            String fullContent = content.toString();
            result.put("content", fullContent.substring(0, Math.min(500, fullContent.length())));
            return result;
        } catch (Exception e) {
            Map<String, String> result = new HashMap<>();
            result.put("error", e.getMessage());
            return result;
        }
    }

    public Object processWebhookRequest(String webhookUrl, Map<String, Object> payload) {
        Map<String, Object> validatedPayload = validator.validatePayload(payload);
        String preparedUrl = urlHelper.prepareWebhookUrl(webhookUrl, validatedPayload);
        return remoteModel.sendWebhook(preparedUrl, validatedPayload);
    }

    public Object initiateDataImport(Map<String, Object> config) {
        Map<String, Object> validatedConfig = validator.validateImportConfig(config);
        java.util.List<String> sourceUrls = webhookProcessor.extractSourceUrls(validatedConfig);
        java.util.List<String> processedUrls = urlHelper.normalizeUrls(sourceUrls);
        return remoteModel.fetchAndImportData(processedUrls, validatedConfig);
    }
}
