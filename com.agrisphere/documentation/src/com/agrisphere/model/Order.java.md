# Order.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order extends BaseEntity {
    private Long buyerId;
    private Long sellerId;
    private List<OrderItem> items = new ArrayList<>();
    private double totalAmount;
    private String currency;
    private OrderStatus status;
    private String shippingAddress;
    private String billingAddress;
    private String paymentMethod;
    private String paymentStatus;
    private String trackingNumber;
    private Long logisticsId;
    private LocalDateTime expectedDeliveryDate;
    private LocalDateTime shippedDate;
    private LocalDateTime deliveredDate;
    private double commissionAmount;
    private String notes;

    public Order() {
        super();
        this.status = OrderStatus.PENDING;
        this.paymentStatus = "PENDING";
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Transaction Lifecycle**: Detailed fields for `expectedDeliveryDate`, `shippedDate`, and `deliveredDate` for precise logistics tracking.
- **Financial Details**: includes `commissionAmount`, which the platform may take from each sale.
- **Logistics Link**: The `logisticsId` links this order to a specific `LogisticsShipment`.
- **Items**: Uses a list of `OrderItem` to support multi-product orders.
