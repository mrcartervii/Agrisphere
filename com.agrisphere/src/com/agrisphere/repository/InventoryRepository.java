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

    public Optional<InventoryItem> findById(Long id) {
        return Optional.ofNullable(inventory.get(id));
    }

    public List<InventoryItem> findByBusinessId(Long businessId) {
        return businessInventory.getOrDefault(businessId, new ArrayList<>());
    }

    public Optional<InventoryItem> findByBusinessIdAndProductId(Long businessId, Long productId) {
        return findByBusinessId(businessId).stream()
                .filter(i -> productId.equals(i.getProductId()))
                .findFirst();
    }

    public void delete(Long id) {
        InventoryItem item = inventory.remove(id);
        if (item != null) {
            List<InventoryItem> businessItems = businessInventory.get(item.getBusinessId());
            if (businessItems != null) {
                businessItems.removeIf(i -> i.getId().equals(id));
            }
        }
    }

    public List<InventoryItem> findLowStock() {
        return inventory.values().stream()
                .filter(InventoryItem::needsReorder)
                .collect(Collectors.toList());
    }
}
