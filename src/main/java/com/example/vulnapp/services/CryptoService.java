package com.example.vulnapp.services;

import com.example.vulnapp.utils.CryptoHelper;
import com.example.vulnapp.processors.EncryptionProcessor;
import com.example.vulnapp.validators.DataValidator;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class CryptoService {
    private final CryptoHelper cryptoHelper = new CryptoHelper();
    private final EncryptionProcessor encryptionProcessor = new EncryptionProcessor();
    private final DataValidator validator = new DataValidator();

    public String hashPassword(String password) {
        return cryptoHelper.simpleHash(password);
    }

    public String processEncryptionRequest(String data, String key) {
        String normalizedKey = validator.normalizeKey(key);
        String preparedData = encryptionProcessor.prepareData(data);
        return cryptoHelper.encryptWithKey(preparedData, normalizedKey);
    }

    public Object initiateSecureStorage(String sensitiveData, Map<String, Object> metadata) {
        Map<String, Object> validatedMetadata = validator.validateMetadata(metadata);
        String processedData = encryptionProcessor.preprocessSensitiveData(sensitiveData, validatedMetadata);
        String encrypted = cryptoHelper.complexEncryptionFlow(processedData);
        return encryptionProcessor.finalizeStorage(encrypted, validatedMetadata);
    }
}
