package com.example.vulnapp.utils;

import java.security.MessageDigest;
import java.util.Base64;

public class CryptoHelper {
    public String simpleHash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    public String encryptWithKey(String data, String key) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < data.length(); i++) {
            result.append((char) (data.charAt(i) ^ key.charAt(i % key.length())));
        }
        return Base64.getEncoder().encodeToString(result.toString().getBytes());
    }

    public String complexEncryptionFlow(String data) {
        return Base64.getEncoder().encodeToString(data.getBytes());
    }
}
