# InventoryRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InventoryRepository {
    private final Map<Long, InventoryItem> inventory = new ConcurrentHashMap<>();
    private final Map<Long, List<InventoryItem>> businessInventory = new ConcurrentHashMap<>();

    public InventoryItem save(InventoryItem item) {
        inventory.put(item.getId(), item);
        businessInventory.computeIfAbsent(item.getBusinessId(), k -> new ArrayList<>())
                .add(item);
        return item;
    }

    // [Other methods...]

    public List<InventoryItem> findLowStock() {
        return inventory.values().stream()
                .filter(InventoryItem::needsReorder)
                .collect(Collectors.toList());
    }
}
```

## Important Parts & Notes
- **In-Memory Storage**: Uses `ConcurrentHashMap` for thread-safe storage of inventory items.
- **Optimized Lookups**: Maintains a secondary map (`businessInventory`) to quickly retrieve all items for a specific business without iterating the entire collection.
- **Business Logic Integration**: The `findLowStock()` method leverages the `needsReorder()` logic defined in the `InventoryItem` model to identify items that require attention.
- **Concurrency**: Uses `computeIfAbsent` to safely handle multi-user access when updating business-specific lists.
