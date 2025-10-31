package com.example.vulnapp.controllers;

import com.example.vulnapp.services.AccessControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/access")
public class AccessControlController {

    @Autowired
    private AccessControlService service;

    @GetMapping("/user/{userId}")
    public Object getUserProfile(@PathVariable String userId) {
        return service.getUserData(userId);
    }

    @GetMapping("/admin/users")
    public Object listAllUsers(@RequestParam(required = false) String role) {
        return service.processUserListRequest(role != null ? role : "");
    }

    @GetMapping("/documents/{docId}")
    public Object getDocument(
            @PathVariable String docId,
            @RequestHeader(value = "X-User-Claims", required = false) String userClaims) {
        return service.initiateDocumentRetrieval(docId, userClaims != null ? userClaims : "{}");
    }
}
