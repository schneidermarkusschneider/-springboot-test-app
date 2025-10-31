package com.example.vulnapp.services;

import com.example.vulnapp.models.AuthModel;
import com.example.vulnapp.utils.SessionHelper;
import com.example.vulnapp.processors.TokenProcessor;
import com.example.vulnapp.validators.AuthValidator;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;

@Service
public class AuthService {
    private final AuthModel authModel = new AuthModel();
    private final SessionHelper sessionHelper = new SessionHelper();
    private final TokenProcessor tokenProcessor = new TokenProcessor();
    private final AuthValidator validator = new AuthValidator();

    public Object authenticateUser(String username, String password) {
        return authModel.findUser(username, password);
    }

    public Object processSessionCreation(Map<String, Object> credentials, boolean rememberMe) {
        Map<String, Object> validatedCreds = validator.validateCredentials(credentials);
        Object user = authModel.findUserByCredentials(validatedCreds);
        String sessionToken = sessionHelper.createSession(user, rememberMe);
        Map<String, Object> result = new HashMap<>();
        result.put("token", sessionToken);
        result.put("user", user);
        return result;
    }

    public Object initiateMfaVerification(Map<String, Object> verificationData) {
        Map<String, Object> userInfo = validator.extractUserInfo(verificationData);
        String code = tokenProcessor.extractMfaCode(verificationData);
        String validatedCode = tokenProcessor.validateCodeFormat(code);
        boolean verificationResult = authModel.verifyMfaCode(userInfo, validatedCode);
        return sessionHelper.finalizeMfaSession(verificationResult, userInfo);
    }
}
