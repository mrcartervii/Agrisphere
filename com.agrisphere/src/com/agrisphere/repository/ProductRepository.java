package com.agrisphere.repository;

import com.agrisphere.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ProductRepository {
    private final Map<Long, Product> products = new ConcurrentHashMap<>();

    public Product save(Product product) {
        products.put(product.getId(), product);
        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public List<Product> findByFarmerId(Long farmerId) {
        return products.values().stream()
                .filter(p -> farmerId.equals(p.getFarmerId()))
                .collect(Collectors.toList());
    }

    public List<Product> findByCategory(String category) {
        return products.values().stream()
                .filter(p -> category.equalsIgnoreCase(p.getCategory()))
                .collect(Collectors.toList());
    }

    public List<Product> findByCountry(String country) {
        return products.values().stream()
                .filter(p -> country.equalsIgnoreCase(p.getOriginCountry()))
                .collect(Collectors.toList());
    }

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

    public void delete(Long id) {
        products.remove(id);
    }
}
