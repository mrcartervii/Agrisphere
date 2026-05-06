# OrderItem.java

## Source Code
```java
package com.agrisphere.model;

public class OrderItem {
    private Long productId;
    private String productName;
    private double quantity;
    private String unit;
    private double unitPrice;
    private double subtotal;

    public OrderItem() {}

    public OrderItem(Long productId, String productName, double quantity, String unit, double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unit = unit;
        this.unitPrice = unitPrice;
        this.subtotal = quantity * unitPrice;
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Data Densilization**: Includes `productName` and `unit` at the item level to preserve order history even if the product catalog changes.
- **Computed Value**: `subtotal` is calculated automatically upon instantiation, ensuring financial consistency.
