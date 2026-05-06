# OrderStatus.java

## Source Code
```java
package com.agrisphere.model;

public enum OrderStatus {
    PENDING, CONFIRMED, PROCESSING, SHIPPED, DELIVERED, CANCELLED, REFUNDED
}
```

## Important Parts & Notes
- **Lifecycle Tracking**: Manages the state of a marketplace transaction from creation (`PENDING`) to completion (`DELIVERED`).
- **AI Forecasting**: Statuses like `DELIVERED` are used by `AIDemandForecastService` to identify successful sales for trend analysis.
