package com.example.vulnapp.processors;

import java.io.*;
import java.net.*;
import java.util.*;

public class UpdateProcessor {
    public String downloadUpdate(String urlString) {
        try {
            URL url = new URL(urlString);
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            reader.close();
            return content.toString();
        } catch (Exception e) {
            return "";
        }
    }

    public Map<String, Object> fetchPluginSource(Map<String, Object> pluginData) {
        String pluginUrl = (String) pluginData.getOrDefault("source_url", "");
        if (!pluginUrl.isEmpty()) {
            return Map.of("code", downloadUpdate(pluginUrl));
        }
        return Map.of("code", pluginData.getOrDefault("inline_code", ""));
    }
}
