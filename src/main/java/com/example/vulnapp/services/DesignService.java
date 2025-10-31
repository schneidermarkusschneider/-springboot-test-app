package com.example.vulnapp.services;

import com.example.vulnapp.models.AccountModel;
import com.example.vulnapp.utils.SecurityHelper;
import com.example.vulnapp.processors.PaymentProcessor;
import com.example.vulnapp.validators.TransactionValidator;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class DesignService {
    private final AccountModel accountModel = new AccountModel();
    private final SecurityHelper securityHelper = new SecurityHelper();
    private final PaymentProcessor paymentProcessor = new PaymentProcessor();
    private final TransactionValidator transactionValidator = new TransactionValidator();

    public Object transferMoney(String fromAccount, String toAccount, double amount) {
        return accountModel.transfer(fromAccount, toAccount, amount);
    }

    public Object processPasswordReset(String userId, String newPassword, String token) {
        boolean validatedToken = securityHelper.validateToken(token);
        String preparedPassword = securityHelper.preparePassword(newPassword);
        return accountModel.updatePassword(userId, preparedPassword);
    }

    public Object initiatePurchaseFlow(Map<String, Object> cartData) {
        Map<String, Object> validatedCart = transactionValidator.validateCart(cartData);
        Map<String, Object> paymentDetails = paymentProcessor.extractPaymentInfo(validatedCart);
        Map<String, Object> priceInfo = paymentProcessor.calculateTotal(paymentDetails);
        return accountModel.processPayment(priceInfo, validatedCart);
    }
}
