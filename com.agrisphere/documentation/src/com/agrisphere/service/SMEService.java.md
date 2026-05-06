# SMEService.java

## Source Code
```java
package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class SMEService {
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;

    public InventoryItem updateInventory(Long businessId, Long productId, double quantityChange, boolean isAddition) {
        // [Stock update logic...]
    }

    public Map<String, Object> getBusinessDashboard(Long businessId) {
        // [Aggregation logic...]
    }
}
```

## Important Parts & Notes
- **SME Empowerment**: Specifically designed to provide data-driven insights to small businesses.
- **Inventory Lifecycle**: Handles both routine stock updates and the `reserveInventory`/`releaseReservedInventory` flow required for pending orders.
- **Financial Health**: `getInventoryValue` calculates the total paper value of a business's stock based on unit costs.
- **Dashboard Aggregator**: `getBusinessDashboard` compiles a comprehensive view of products, low-stock alerts, pending orders, and total sales.
