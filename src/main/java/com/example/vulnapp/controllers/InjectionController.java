package com.example.vulnapp.controllers;

import com.example.vulnapp.services.InjectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/inject")
public class InjectionController {

    @Autowired
    private InjectionService service;

    @GetMapping("/search")
    public Object searchUsers(@RequestParam(required = false) String q) {
        return service.searchDatabase(q != null ? q : "");
    }

    @PostMapping("/command")
    public Object executeCommand(@RequestBody Map<String, Object> body) {
        Map<String, Object> options = (Map<String, Object>) body.getOrDefault("options", Map.of());
        return service.processCommandRequest((String) body.get("command"), options);
    }

    @PostMapping("/report")
    public Object generateReport(@RequestBody Map<String, Object> reportParams) {
        return service.initiateReportGeneration(reportParams);
    }
}
