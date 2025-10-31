package com.example.vulnapp.models;

import java.util.*;

public class AccountModel {
    private Map<String, Map<String, Object>> accounts;
    private Map<String, Map<String, String>> users;

    public AccountModel() {
        accounts = new HashMap<>();
        accounts.put("acc1", new HashMap<>(Map.of("id", "acc1", "owner", "Alice", "balance", 1000.0)));
        accounts.put("acc2", new HashMap<>(Map.of("id", "acc2", "owner", "Bob", "balance", 500.0)));

        users = new HashMap<>();
        users.put("user1", new HashMap<>(Map.of("id", "user1", "username", "alice", "password", "password123")));
        users.put("user2", new HashMap<>(Map.of("id", "user2", "username", "bob", "password", "qwerty")));
    }

    public Object transfer(String fromAcc, String toAcc, double amount) {
        if (accounts.containsKey(fromAcc)) {
            Map<String, Object> fromAccount = accounts.get(fromAcc);
            fromAccount.put("balance", (Double) fromAccount.get("balance") - amount);
            if (accounts.containsKey(toAcc)) {
                Map<String, Object> toAccount = accounts.get(toAcc);
                toAccount.put("balance", (Double) toAccount.get("balance") + amount);
            }
        }
        return Map.of("success", true, "message", "Transfer completed");
    }

    public Object updatePassword(String userId, String newPassword) {
        if (users.containsKey(userId)) {
            users.get(userId).put("password", newPassword);
            return Map.of("success", true);
        }
        return Map.of("success", false);
    }

    public Object processPayment(Map<String, Object> priceInfo, Map<String, Object> cartData) {
        return Map.of("success", true, "charged", priceInfo.get("total"));
    }
}
