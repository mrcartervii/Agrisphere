package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class SMEService {
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;

    public SMEService(InventoryRepository inventoryRepository, OrderRepository orderRepository) {
        this.inventoryRepository = inventoryRepository;
        this.orderRepository = orderRepository;
    }

    public InventoryItem addInventoryItem(InventoryItem item) {
        return inventoryRepository.save(item);
    }

    public InventoryItem updateInventory(Long businessId, Long productId, double quantityChange, boolean isAddition) {
        InventoryItem item = inventoryRepository.findByBusinessIdAndProductId(businessId, productId)
                .orElseThrow(() -> new IllegalArgumentException("Inventory item not found"));

        if (isAddition) {
            item.setQuantityOnHand(item.getQuantityOnHand() + quantityChange);
        } else {
            if (item.getQuantityOnHand() < quantityChange) {
                throw new IllegalArgumentException("Insufficient inventory");
            }
            item.setQuantityOnHand(item.getQuantityOnHand() - quantityChange);
        }

        item.setUpdatedAt(LocalDateTime.now());
        return inventoryRepository.save(item);
    }

    public InventoryItem reserveInventory(Long businessId, Long productId, double quantity) {
        InventoryItem item = inventoryRepository.findByBusinessIdAndProductId(businessId, productId)
                .orElseThrow(() -> new IllegalArgumentException("Inventory item not found"));

        if (item.getAvailableQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient available inventory");
        }

        item.setQuantityReserved(item.getQuantityReserved() + quantity);
        return inventoryRepository.save(item);
    }

    public InventoryItem releaseReservedInventory(Long businessId, Long productId, double quantity) {
        InventoryItem item = inventoryRepository.findByBusinessIdAndProductId(businessId, productId)
                .orElseThrow(() -> new IllegalArgumentException("Inventory item not found"));

        if (item.getQuantityReserved() < quantity) {
            throw new IllegalArgumentException("Insufficient reserved inventory");
        }

        item.setQuantityReserved(item.getQuantityReserved() - quantity);
        return inventoryRepository.save(item);
    }

    public List<InventoryItem> getInventoryReport(Long businessId) {
        return inventoryRepository.findByBusinessId(businessId);
    }

    public List<InventoryItem> getLowStockAlert(Long businessId) {
        return inventoryRepository.findByBusinessId(businessId).stream()
                .filter(InventoryItem::needsReorder)
                .collect(Collectors.toList());
    }

    public double getInventoryValue(Long businessId) {
        return inventoryRepository.findByBusinessId(businessId).stream()
                .mapToDouble(item -> item.getQuantityOnHand() * item.getUnitCost())
                .sum();
    }

    public Map<String, Object> getBusinessDashboard(Long businessId) {
        Map<String, Object> dashboard = new HashMap<>();

        // Inventory summary
        List<InventoryItem> inventory = inventoryRepository.findByBusinessId(businessId);
        int totalProducts = inventory.size();
        int lowStockItems = (int) inventory.stream().filter(InventoryItem::needsReorder).count();
        double totalInventoryValue = inventory.stream()
                .mapToDouble(i -> i.getQuantityOnHand() * i.getUnitCost())
                .sum();

        // Order summary
        List<Order> orders = orderRepository.findBySellerId(businessId);
        long pendingOrders = orders.stream().filter(o -> o.getStatus() == OrderStatus.PENDING).count();
        long processingOrders = orders.stream().filter(o -> o.getStatus() == OrderStatus.PROCESSING).count();
        long completedOrders = orders.stream().filter(o -> o.getStatus() == OrderStatus.DELIVERED).count();
        double totalSales = orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getTotalAmount)
                .sum();

        dashboard.put("totalProducts", totalProducts);
        dashboard.put("lowStockItems", lowStockItems);
        dashboard.put("totalInventoryValue", totalInventoryValue);
        dashboard.put("pendingOrders", pendingOrders);
        dashboard.put("processingOrders", processingOrders);
        dashboard.put("completedOrders", completedOrders);
        dashboard.put("totalSales", totalSales);

        return dashboard;
    }
}
