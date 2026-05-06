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

    public MarketplaceService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Product listProduct(Product product) {
        product.setStatus(ProductStatus.AVAILABLE);
        return productRepository.save(product);
    }

    public List<Product> getAllAvailableProducts() {
        return productRepository.findAvailable();
    }

    public List<Product> searchProducts(String keyword, String category, String country, Double minPrice, Double maxPrice) {
        List<Product> results = productRepository.findAvailable();

        if (keyword != null && !keyword.isEmpty()) {
            results = results.stream()
                    .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                            p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (category != null && !category.isEmpty()) {
            results = results.stream()
                    .filter(p -> p.getCategory().equalsIgnoreCase(category))
                    .collect(Collectors.toList());
        }

        if (country != null && !country.isEmpty()) {
            results = results.stream()
                    .filter(p -> p.getOriginCountry().equalsIgnoreCase(country))
                    .collect(Collectors.toList());
        }

        if (minPrice != null) {
            results = results.stream()
                    .filter(p -> p.getPricePerUnit() >= minPrice)
                    .collect(Collectors.toList());
        }

        if (maxPrice != null) {
            results = results.stream()
                    .filter(p -> p.getPricePerUnit() <= maxPrice)
                    .collect(Collectors.toList());
        }

        return results;
    }

    public Order createOrder(Long buyerId, Long sellerId, List<OrderItem> items, String shippingAddress) {
        Order order = new Order();
        order.setBuyerId(buyerId);
        order.setSellerId(sellerId);
        order.setItems(items);
        order.setShippingAddress(shippingAddress);
        order.setStatus(OrderStatus.PENDING);
        order.setCurrency("USD");

        double total = items.stream().mapToDouble(OrderItem::getSubtotal).sum();
        order.setTotalAmount(total);
        order.setCommissionAmount(total * COMMISSION_RATE);

        // Update product availability
        for (OrderItem item : items) {
            productRepository.findById(item.getProductId()).ifPresent(product -> {
                product.setQuantity(product.getQuantity() - item.getQuantity());
                if (product.getQuantity() <= 0) {
                    product.setStatus(ProductStatus.SOLD);
                }
                productRepository.save(product);
            });
        }

        return orderRepository.save(order);
    }

    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());

        if (status == OrderStatus.SHIPPED) {
            order.setShippedDate(LocalDateTime.now());
        } else if (status == OrderStatus.DELIVERED) {
            order.setDeliveredDate(LocalDateTime.now());
        }

        return orderRepository.save(order);
    }

    public List<Order> getBuyerOrders(Long buyerId) {
        return orderRepository.findByBuyerId(buyerId);
    }

    public List<Order> getSellerOrders(Long sellerId) {
        return orderRepository.findBySellerId(sellerId);
    }

    public Optional<Order> getOrder(Long orderId) {
        return orderRepository.findById(orderId);
    }

    public List<Product> getRecommendations(Long buyerId, int limit) {
        // Simple recommendation based on popular categories
        List<Order> buyerOrders = orderRepository.findByBuyerId(buyerId);
        Map<String, Long> categoryCount = new HashMap<>();

        for (Order order : buyerOrders) {
            for (OrderItem item : order.getItems()) {
                productRepository.findById(item.getProductId()).ifPresent(product -> {
                    categoryCount.merge(product.getCategory(), 1L, Long::sum);
                });
            }
        }

        String preferredCategory = categoryCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        if (preferredCategory != null) {
            return productRepository.findByCategory(preferredCategory).stream()
                    .filter(p -> p.getStatus() == ProductStatus.AVAILABLE)
                    .limit(limit)
                    .collect(Collectors.toList());
        }

        return getAllAvailableProducts().stream().limit(limit).collect(Collectors.toList());
    }
}
