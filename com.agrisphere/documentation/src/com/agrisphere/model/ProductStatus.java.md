# ProductStatus.java

## Source Code
```java
package com.agrisphere.model;

public enum ProductStatus {
    AVAILABLE, RESERVED, SOLD, OUT_OF_STOCK, EXPIRED, DISCONTINUED
}
```

## Important Parts & Notes
- **Inventory Control**: Determines if a product is visible in the marketplace catalog.
- **Automation**: Logic can be added to mark products as `EXPIRED` based on their harvest/expiry dates.
