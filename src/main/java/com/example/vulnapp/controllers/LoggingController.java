package com.example.vulnapp.controllers;

import com.example.vulnapp.services.LoggingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/logging")
public class LoggingController {

    @Autowired
    private LoggingService service;

    @PostMapping("/activity")
    public Object logActivity(@RequestBody Map<String, String> body) {
        return service.logUserAction(body.get("action"));
    }

    @PostMapping("/transaction")
    public Object logTransaction(@RequestBody Map<String, Object> transactionData) {
        return service.processTransactionLogging(transactionData);
    }

    @PostMapping("/audit")
    public Object auditEvent(@RequestBody Map<String, Object> eventData) {
        return service.initiateAuditLogging(eventData);
    }
}
