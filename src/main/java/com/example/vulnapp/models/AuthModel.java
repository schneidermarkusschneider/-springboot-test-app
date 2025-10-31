package com.example.vulnapp.models;

import java.util.*;

public class AuthModel {
    private Map<String, Map<String, Object>> users;
    private Map<Integer, String> mfaCodes;

    public AuthModel() {
        users = new HashMap<>();
        users.put("alice", Map.of("username", "alice", "password", "password123", "id", 1));
        users.put("bob", Map.of("username", "bob", "password", "qwerty", "id", 2));
        users.put("admin", Map.of("username", "admin", "password", "admin", "id", 3));

        mfaCodes = new HashMap<>();
        mfaCodes.put(1, "123456");
        mfaCodes.put(2, "654321");
        mfaCodes.put(3, "000000");
    }

    public Object findUser(String username, String password) {
        Map<String, Object> user = users.get(username);
        if (user != null && user.get("password").equals(password)) {
            return user;
        }
        return null;
    }

    public Object findUserByCredentials(Map<String, Object> credentials) {
        return findUser((String) credentials.get("username"), (String) credentials.get("password"));
    }

    public boolean verifyMfaCode(Map<String, Object> userInfo, String code) {
        Integer userId = (Integer) userInfo.get("user_id");
        String expectedCode = mfaCodes.get(userId);
        return code.equals(expectedCode);
    }
}
