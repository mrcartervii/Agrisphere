package com.agrisphere.service;

import com.agrisphere.model.FinancialTransaction;
import com.agrisphere.model.TransactionStatus;
import com.agrisphere.model.TransactionType;
import com.agrisphere.repository.TransactionRepository;

public class PaymentService {
    private final TransactionRepository transactionRepository;

    public PaymentService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public FinancialTransaction processPayment(Long orderId, Long userId, double amount, String buyerContinent, String sellerContinent, String paymentMethod) {
        FinancialTransaction tx = new FinancialTransaction();
        tx.setOrderId(orderId);
        tx.setUserId(userId);
        tx.setType(TransactionType.PURCHASE);
        
        // Add continent cross-border fee logic
        double crossBorderFee = 0.0;
        if (buyerContinent != null && sellerContinent != null && !buyerContinent.equalsIgnoreCase(sellerContinent)) {
            crossBorderFee = amount * 0.05; // 5% fee for cross-continent transactions
            tx.getMetadata().put("crossBorderFee", crossBorderFee);
            tx.getMetadata().put("buyerContinent", buyerContinent);
            tx.getMetadata().put("sellerContinent", sellerContinent);
        }
        
        tx.setAmount(amount + crossBorderFee);
        tx.setCurrency("USD");
        tx.setPaymentMethod(paymentMethod != null ? paymentMethod : "CREDIT_CARD");
        tx.setStatus(TransactionStatus.COMPLETED); // Simulate successful payment
        tx.setTransactionReference("REF-" + System.currentTimeMillis());
        
        return transactionRepository.save(tx);
    }
}
