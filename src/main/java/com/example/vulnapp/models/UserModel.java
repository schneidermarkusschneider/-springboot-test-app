package com.example.vulnapp.models;

import java.util.*;

public class UserModel {
    private Map<String, Map<String, Object>> users;
    private Map<String, Map<String, Object>> documents;

    public UserModel() {
        users = new HashMap<>();
        users.put("1", Map.of("id", "1", "name", "Alice", "role", "user", "email", "alice@example.com", "ssn", "123-45-6789"));
        users.put("2", Map.of("id", "2", "name", "Bob", "role", "admin", "email", "bob@example.com", "ssn", "987-65-4321"));
        users.put("3", Map.of("id", "3", "name", "Charlie", "role", "user", "email", "charlie@example.com", "ssn", "456-78-9012"));

        documents = new HashMap<>();
        documents.put("doc1", Map.of("id", "doc1", "title", "Public Document", "content", "This is public", "owner", "1"));
        documents.put("doc2", Map.of("doc2", "id", "title", "Private Document", "content", "Secret data", "owner", "2"));
        documents.put("doc3", Map.of("id", "doc3", "title", "Confidential Document", "content", "Top secret", "owner", "2"));
    }

    public Object fetchById(String userId) {
        return users.getOrDefault(userId, new HashMap<>());
    }

    public Object retrieveMultiple(Object filterResult) {
        return new ArrayList<>(users.values());
    }

    public Object getDocumentWithValidation(String docId, boolean accessGranted) {
        return documents.getOrDefault(docId, new HashMap<>());
    }
}
