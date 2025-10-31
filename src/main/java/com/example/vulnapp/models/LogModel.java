package com.example.vulnapp.models;

import java.util.*;

public class LogModel {
    private List<Object> logs = new ArrayList<>();

    public boolean storeLog(Object logEntry) {
        logs.add(logEntry);
        return true;
    }
}
