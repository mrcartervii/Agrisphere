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

    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    public List<Order> findByBuyerId(Long buyerId) {
        return orders.values().stream()
                .filter(o -> buyerId.equals(o.getBuyerId()))
                .collect(Collectors.toList());
    }

    public List<Order> findBySellerId(Long sellerId) {
        return orders.values().stream()
                .filter(o -> sellerId.equals(o.getSellerId()))
                .collect(Collectors.toList());
    }

    public List<Order> findByStatus(OrderStatus status) {
        return orders.values().stream()
                .filter(o -> o.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Order> findByLogisticsId(Long logisticsId) {
        return orders.values().stream()
                .filter(o -> logisticsId.equals(o.getLogisticsId()))
                .collect(Collectors.toList());
    }
}
