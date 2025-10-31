package com.example.vulnapp.processors;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;

public class ClaimProcessor {
    public Object parseClaims(String claimsStr) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(claimsStr, Map.class);
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}
