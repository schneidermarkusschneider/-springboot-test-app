package com.example.vulnapp.utils;

import java.util.*;

public class SerializationHelper {
    public String processPluginCode(Map<String, Object> source) {
        return (String) source.getOrDefault("code", "");
    }
}
