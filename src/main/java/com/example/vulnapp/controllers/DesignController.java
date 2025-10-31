package com.example.vulnapp.controllers;

import com.example.vulnapp.services.DesignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/design")
public class DesignController {

    @Autowired
    private DesignService service;

    @PostMapping("/transfer")
    public Object transferFunds(@RequestBody Map<String, Object> body) {
        return service.transferMoney(
            (String) body.get("from"),
            (String) body.get("to"),
            ((Number) body.get("amount")).doubleValue()
        );
    }

    @PostMapping("/reset-password")
    public Object resetPassword(@RequestBody Map<String, String> body) {
        String token = body.getOrDefault("token", "");
        return service.processPasswordReset(
            body.get("user_id"),
            body.get("new_password"),
            token
        );
    }

    @PostMapping("/purchase")
    public Object processPurchase(@RequestBody Map<String, Object> cartData) {
        return service.initiatePurchaseFlow(cartData);
    }
}
