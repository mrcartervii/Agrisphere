# FinancialTransaction.java

## Source Code
```java
package com.agrisphere.model;

import java.util.HashMap;
import java.util.Map;

public class FinancialTransaction extends BaseEntity {
    private Long orderId;
    private Long userId;
    private TransactionType type;
    private double amount;
    private String currency;
    private TransactionStatus status;
    private String paymentMethod;
    private String transactionReference;
    private String description;
    private Map<String, Object> metadata = new HashMap<>();

    public FinancialTransaction() {
        super();
        this.status = TransactionStatus.PENDING;
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Audit Trail**: Every financial movement (Payment, Refund, Commission) is recorded with a `transactionReference`.
- **Linked Records**: Points back to both `orderId` and `userId`.
- **Extensibility**: `metadata` map can store continent-specific payment details (e.g., M-Pesa IDs for Africa, SWIFT codes).
