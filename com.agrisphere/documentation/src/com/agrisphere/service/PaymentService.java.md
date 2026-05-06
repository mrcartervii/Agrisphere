# PaymentService.java

## Source Code
```java
package com.agrisphere.service;

import com.agrisphere.model.FinancialTransaction;
import com.agrisphere.model.TransactionStatus;
import com.agrisphere.model.TransactionType;
import com.agrisphere.repository.TransactionRepository;

public class PaymentService {
    private final TransactionRepository transactionRepository;

    public FinancialTransaction processPayment(Long orderId, Long userId, double amount, String buyerContinent, String sellerContinent, String paymentMethod) {
        // [Transaction initialization...]
        double crossBorderFee = 0.0;
        if (buyerContinent != null && sellerContinent != null && !buyerContinent.equalsIgnoreCase(sellerContinent)) {
            crossBorderFee = amount * 0.05; // 5% fee for cross-continent transactions
        }
        // ...
    }
}
```

## Important Parts & Notes
- **Continent-Aware Pricing**: implementing cross-border trade logic by applying a 5% bonus fee if the buyer and seller are on different continents.
- **Transaction Recording**: Every payment is serialized and saved to the `TransactionRepository` for auditing.
- **Simulation**: Currently simulates a "Completed" status, simulating a successful payment gateway integration.
