# TransactionRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.model.FinancialTransaction;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TransactionRepository {
    private final Map<Long, FinancialTransaction> transactions = new ConcurrentHashMap<>();

    public FinancialTransaction save(FinancialTransaction transaction) {
        transactions.put(transaction.getId(), transaction);
        return transaction;
    }

    public FinancialTransaction findById(Long id) {
        return transactions.get(id);
    }
}
```

## Important Parts & Notes
- **Financial Ledger**: A simple but critical repository for recording all monetary movements on the platform.
- **Security Context**: Provides the lookup mechanism for standard financial auditing and status checking.
