# InventoryItem.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;

public class InventoryItem extends BaseEntity {
    private Long businessId;
    private Long productId;
    private String productName;
    private double quantityOnHand;
    private double quantityReserved;
    private double quantityOrdered;
    private String unit;
    private double reorderPoint;
    private double reorderQuantity;
    private String storageLocation;
    private String batchNumber;
    private LocalDateTime expiryDate;
    private double unitCost;
    private String currency;

    public InventoryItem() {
        super();
        this.quantityOnHand = 0;
        this.quantityReserved = 0;
        this.quantityOrdered = 0;
    }

    public double getAvailableQuantity() {
        return quantityOnHand - quantityReserved;
    }

    public boolean needsReorder() {
        return getAvailableQuantity() <= reorderPoint;
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **SME Management**: specifically designed for Small and Medium Enterprises to track stock levels.
- **Logic**: `getAvailableQuantity()` and `needsReorder()` provide immediate actionable insights for business owners.
- **Storage**: Tracks `storageLocation` and `batchNumber` for warehouse management.
- **Financial Tracking**: Includes `unitCost` for calculating inventory value.
