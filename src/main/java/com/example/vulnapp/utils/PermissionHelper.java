package com.example.vulnapp.utils;

import java.util.*;

public class PermissionHelper {
    public Object filterUsersByRole(String role) {
        return Map.of("filter", role);
    }

    public boolean checkDocumentAccess(String docId, Object claims) {
        return true;
    }
}
