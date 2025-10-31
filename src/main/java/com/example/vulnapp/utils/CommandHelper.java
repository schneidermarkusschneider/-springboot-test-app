package com.example.vulnapp.utils;

import java.io.*;
import java.util.*;

public class CommandHelper {
    public Map<String, Object> prepareCommand(String commandData, Map<String, Object> options) {
        Map<String, Object> prepared = new HashMap<>();
        prepared.put("cmd", commandData);
        prepared.put("useShell", options.containsKey("shell_mode") && (boolean) options.get("shell_mode"));
        return prepared;
    }

    public Object executeSystemCommand(Map<String, Object> preparedCommand) {
        try {
            String cmd = (String) preparedCommand.get("cmd");
            Process process = Runtime.getRuntime().exec(cmd);

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            StringBuilder error = new StringBuilder();
            while ((line = errorReader.readLine()) != null) {
                error.append(line).append("\n");
            }

            return Map.of("output", output.toString(), "error", error.toString());
        } catch (Exception e) {
            return Map.of("output", "", "error", e.getMessage());
        }
    }
}
