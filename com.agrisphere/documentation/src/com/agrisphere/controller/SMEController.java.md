# SMEController.java

## Source Code
```java
package com.agrisphere.controller;

import com.agrisphere.model.InventoryItem;
import com.agrisphere.service.SMEService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SMEController extends BaseController {
    private final SMEService smeService;

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/inventory") && params.containsKey("businessId")) {
            // [Fetch inventory report...]
        } else if (path.endsWith("/dashboard")) {
            // [Fetch aggregated business dashboard...]
        }
        // ...
    }

    // [POST handlers for adjust/reserve...]
}
```

## Important Parts & Notes
- **SME Logic Hub**: Specifically handles endpoints for business inventory, low-stock alerts, and overall dashboard analytics.
- **Data Aggregation**: The `/dashboard` endpoint returns a rich set of business pointers (total sales, inventory value, pending orders) compiled by the service layer.
- **Inventory Maintenance**: Exposes endpoints for adjusting (`/adjust`) and reserving (`/reserve`) stock, critical for business operations.
- **Asset Valuation**: The `/inventory-value` endpoint provides real-time paper valuation of a business's current holdings.
