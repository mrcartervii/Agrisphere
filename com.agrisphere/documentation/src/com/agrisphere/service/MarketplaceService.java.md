# MarketplaceService.java

## Source Code
```java
package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class MarketplaceService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private static final double COMMISSION_RATE = 0.05; // 5% commission

    public Order createOrder(Long buyerId, Long sellerId, List<OrderItem> items, String shippingAddress) {
        // [Order creation and inventory deduction...]
    }

    public List<Product> getRecommendations(Long buyerId, int limit) {
        // [Category-based recommendations...]
    }
}
```

## Important Parts & Notes
- **Core Commerce Logic**: Handles the transition from a product listing to a finished `Order`.
- **Revenue Model**: Enforces a 5% platform `COMMISSION_RATE` on every transaction.
- **Inventory Synchronization**: Automatically reduces product quantity when an order is placed and marks items as `SOLD` if stock reaches zero.
- **Advanced Search**: `searchProducts` supports multi-dimensional filtering by keyword, category, country, and price range.
- **Personalization**: `getRecommendations` analyzes a buyer's history to suggest products from their most-purchased categories.
