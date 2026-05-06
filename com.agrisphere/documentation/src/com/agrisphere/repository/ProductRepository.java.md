# ProductRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ProductRepository {
    private final Map<Long, Product> products = new ConcurrentHashMap<>();

    // [CRUD methods...]

    public List<Product> findAvailable() {
        return products.values().stream()
                .filter(p -> p.getStatus() == ProductStatus.AVAILABLE)
                .filter(p -> p.getQuantity() > 0)
                .collect(Collectors.toList());
    }

    public List<Product> search(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword) ||
                        p.getDescription().toLowerCase().contains(lowerKeyword) ||
                        p.getCategory().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }
}
```

## Important Parts & Notes
- **Marketplace Logic**: `findAvailable()` is the core method for the frontend marketplace, ensuring users only see items in stock and ready for sale.
- **Global Discovery**: `search()` allows users to find products across name, description, and category, supporting keyword-based browsing.
- **Regional Filtering**: `findByCountry()` supports localized supply chain discovery.
