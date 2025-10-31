package com.example.vulnapp.models;

import java.io.*;
import java.net.*;
import java.util.*;

public class RemoteModel {
    public Object sendWebhook(String urlString, Map<String, Object> payload) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonPayload = payload.toString();
            OutputStream os = conn.getOutputStream();
            os.write(jsonPayload.getBytes());
            os.flush();

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            String respText = response.toString();
            return Map.of("success", true, "response", respText.substring(0, Math.min(200, respText.length())));
        } catch (Exception e) {
            return Map.of("success", false, "error", e.getMessage());
        }
    }

    public Object fetchAndImportData(List<String> urls, Map<String, Object> config) {
        List<Map<String, Object>> results = new ArrayList<>();
        for (String urlString : urls) {
            try {
                URL url = new URL(urlString);
                BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line);
                }
                reader.close();

                String data = content.toString();
                Map<String, Object> result = new HashMap<>();
                result.put("url", urlString);
                result.put("data", data.substring(0, Math.min(100, data.length())));
                results.add(result);
            } catch (Exception e) {
                Map<String, Object> result = new HashMap<>();
                result.put("url", urlString);
                result.put("error", e.getMessage());
                results.add(result);
            }
        }
        return Map.of("imported", results);
    }
}
