# ShipmentStatus.java

## Source Code
```java
package com.agrisphere.model;

public enum ShipmentStatus {
    PENDING, BOOKED, PICKED_UP, IN_TRANSIT, AT_CUSTOMS, DELIVERED, DELAYED, CANCELLED
}
```

## Important Parts & Notes
- **Trade Compliance**: Includes `AT_CUSTOMS`, highlighting the logistical complexity of cross-border trade handled by the platform.
- **Logistics Integration**: Used by `LogisticsService` to provide real-time updates to buyers and sellers.
