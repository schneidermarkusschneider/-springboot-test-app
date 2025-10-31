package com.example.vulnapp.services;

import com.example.vulnapp.models.UserModel;
import com.example.vulnapp.utils.PermissionHelper;
import com.example.vulnapp.processors.ClaimProcessor;
import org.springframework.stereotype.Service;

@Service
public class AccessControlService {
    private final UserModel userModel = new UserModel();
    private final PermissionHelper permissionHelper = new PermissionHelper();
    private final ClaimProcessor claimProcessor = new ClaimProcessor();

    public Object getUserData(String userId) {
        return userModel.fetchById(userId);
    }

    public Object processUserListRequest(String role) {
        Object filteredData = permissionHelper.filterUsersByRole(role);
        return userModel.retrieveMultiple(filteredData);
    }

    public Object initiateDocumentRetrieval(String docId, String userClaims) {
        Object processedClaims = claimProcessor.parseClaims(userClaims);
        boolean validatedAccess = permissionHelper.checkDocumentAccess(docId, processedClaims);
        return userModel.getDocumentWithValidation(docId, validatedAccess);
    }
}
