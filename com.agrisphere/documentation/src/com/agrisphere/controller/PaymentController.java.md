# PaymentController.java

## Source Code
```java
package com.agrisphere.controller;

import com.agrisphere.model.FinancialTransaction;
import com.agrisphere.service.PaymentService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.Map;

public class PaymentController extends BaseController {
    private final PaymentService paymentService;

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        if (exchange.getRequestURI().getPath().endsWith("/process")) {
            ProcessPaymentRequest req = parseBody(exchange, ProcessPaymentRequest.class);
            Long userId = getAuthUserId(exchange);
            // ...
            FinancialTransaction tx = paymentService.processPayment(req.orderId, userId, req.amount, req.buyerContinent, req.sellerContinent, req.paymentMethod);
            sendResponse(exchange, 201, gson.toJson(tx));
        }
    }

    // [Inner Request DTO...]
}
```

## Important Parts & Notes
- **Financial Gateway API**: The `/process` endpoint triggers the continent-aware payment processing logic.
- **Transaction Context**: Requires details like `buyerContinent` and `sellerContinent` from the request body to facilitate fee calculation.
- **Security Check**: verifies the presence of an authenticated user ID before processing a transaction.
- **Response Format**: Returns the completed `FinancialTransaction` object, allowing the frontend to show confirmation or reference numbers.
