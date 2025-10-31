package com.example.vulnapp.processors;

import java.util.*;

public class PaymentProcessor {
    public Map<String, Object> extractPaymentInfo(Map<String, Object> cart) {
        return cart;
    }

    public Map<String, Object> calculateTotal(Map<String, Object> paymentDetails) {
        Object userPrice = paymentDetails.getOrDefault("total", 0);
        Map<String, Object> result = new HashMap<>();
        result.put("total", userPrice);
        result.put("currency", "USD");
        return result;
    }
}
