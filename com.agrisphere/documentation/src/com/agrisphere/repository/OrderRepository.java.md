# OrderRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class OrderRepository {
    private final Map<Long, Order> orders = new ConcurrentHashMap<>();

    public Order save(Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    // [Retrieval methods for buyer, seller, status, etc.]
}
```

## Important Parts & Notes
- **Transactional History**: Stores every marketplace order, providing the "Ground Truth" for financial and logistical services.
- **Multi-Perspective Search**: Supports finding orders by buyer, seller, or logistical ID, allowing all platform actors to see their relevant data.
- **AI Training Data**: This repository is the source of truth for the `AIDemandForecastService`, which iterates over `orders` to identify purchase patterns.
