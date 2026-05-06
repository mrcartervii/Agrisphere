package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class AIDemandForecastService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public AIDemandForecastService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public ForecastResult forecastDemand(String productCategory, String region, int days) {
        List<Order> historicalOrders = getHistoricalOrders(productCategory, region);

        if (historicalOrders.isEmpty()) {
            return new ForecastResult(productCategory, region, 0, 0, "Insufficient data");
        }

        // Calculate trends
        double averageDailyDemand = calculateAverageDailyDemand(historicalOrders);
        double growthRate = calculateGrowthRate(historicalOrders);
        double seasonalityFactor = calculateSeasonalityFactor(productCategory, LocalDateTime.now());

        double predictedDemand = averageDailyDemand * days * (1 + growthRate) * seasonalityFactor;
        double confidenceInterval = calculateConfidenceInterval(historicalOrders);

        return new ForecastResult(productCategory, region, predictedDemand, confidenceInterval, "HIGH");
    }

    private List<Order> getHistoricalOrders(String productCategory, String region) {
        return orderRepository.findAll().stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .filter(o -> {
                    for (OrderItem item : o.getItems()) {
                        return productRepository.findById(item.getProductId())
                                .map(p -> p.getCategory().equalsIgnoreCase(productCategory) &&
                                        p.getOriginCountry().equalsIgnoreCase(region))
                                .orElse(false);
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }

    private double calculateAverageDailyDemand(List<Order> orders) {
        if (orders.isEmpty()) return 0;

        // Simplified calculation
        double totalQuantity = orders.stream()
                .flatMapToDouble(o -> o.getItems().stream().mapToDouble(OrderItem::getQuantity))
                .sum();

        long daysSpan = orders.stream()
                .mapToLong(o -> java.time.Duration.between(o.getCreatedAt(), LocalDateTime.now()).toDays())
                .max()
                .orElse(1);

        return totalQuantity / Math.max(daysSpan, 1);
    }

    private double calculateGrowthRate(List<Order> orders) {
        // Simplified growth calculation
        if (orders.size() < 2) return 0;

        List<Order> sorted = orders.stream()
                .sorted(Comparator.comparing(Order::getCreatedAt))
                .collect(Collectors.toList());

        int halfSize = sorted.size() / 2;
        List<Order> firstHalf = sorted.subList(0, halfSize);
        List<Order> secondHalf = sorted.subList(halfSize, sorted.size());

        double firstAvg = firstHalf.stream()
                .flatMapToDouble(o -> o.getItems().stream().mapToDouble(OrderItem::getQuantity))
                .average()
                .orElse(0);

        double secondAvg = secondHalf.stream()
                .flatMapToDouble(o -> o.getItems().stream().mapToDouble(OrderItem::getQuantity))
                .average()
                .orElse(0);

        if (firstAvg == 0) return 0;
        return (secondAvg - firstAvg) / firstAvg;
    }

    private double calculateSeasonalityFactor(String productCategory, LocalDateTime date) {
        int month = date.getMonthValue();

        // Seasonal factors for different product categories
        Map<String, Map<Integer, Double>> seasonalityMap = Map.of(
                "fruits", Map.of(6, 1.5, 7, 1.5, 8, 1.4, 9, 1.3, 12, 1.2, 1, 1.1),
                "vegetables", Map.of(3, 1.3, 4, 1.4, 5, 1.3, 6, 1.2),
                "grains", Map.of(8, 1.3, 9, 1.4, 10, 1.3),
                "livestock", Map.of(12, 1.6, 1, 1.4, 7, 1.3), // Peaks during festive and holiday seasons
                "dairy", Map.of(5, 1.2, 6, 1.2, 11, 1.1, 12, 1.1), // Slight peak in cooler/festive months
                "seeds", Map.of(3, 1.8, 4, 1.6, 9, 1.5, 10, 1.3), // Massive peaks before planting seasons
                "fertilizers", Map.of(3, 1.7, 4, 1.5, 9, 1.4, 10, 1.2) // Peaks aligned with seed demand
        );

        return seasonalityMap.getOrDefault(productCategory.toLowerCase(), new HashMap<>())
                .getOrDefault(month, 1.0);
    }

    private double calculateConfidenceInterval(List<Order> orders) {
        // Simplified confidence calculation
        double stdDev = orders.stream()
                .flatMapToDouble(o -> o.getItems().stream().mapToDouble(OrderItem::getQuantity))
                .map(q -> Math.pow(q - calculateAverageDailyDemand(orders), 2))
                .average()
                .orElse(0);

        return Math.sqrt(stdDev) * 1.96; // 95% confidence interval
    }

    public List<SmartMatchResult> smartMatchFarmersToBuyers(Long buyerId, int limit) {
        List<Product> availableProducts = productRepository.findAvailable();
        List<SmartMatchResult> matches = new ArrayList<>();

        for (Product product : availableProducts) {
            double matchScore = calculateMatchScore(product, buyerId);
            matches.add(new SmartMatchResult(product, matchScore));
        }

        matches.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        return matches.stream().limit(limit).collect(Collectors.toList());
    }

    private double calculateMatchScore(Product product, Long buyerId) {
        double score = 0;

        // Price score (lower price = higher score)
        score += Math.max(0, 100 - product.getPricePerUnit()) * 0.3;

        // Quality score
        if ("PREMIUM".equals(product.getQualityGrade())) score += 40; // Increased weight
        else if ("STANDARD".equals(product.getQualityGrade())) score += 20;
        else score += 10;

        // Organic bonus
        if (product.isOrganic()) score += 25;

        // Freshness score
        if (product.getHarvestDate() != null) {
            long daysSinceHarvest = java.time.Duration.between(product.getHarvestDate(), LocalDateTime.now()).toDays();
            score += Math.max(0, 30 - daysSinceHarvest);
        }

        // Continental Trade Bonus (Simulated)
        // In production, we'd fetch the buyer and compare continents
        score += 15; 

        return score;
    }

    public static class ForecastResult {
        private final String productCategory;
        private final String region;
        private final double predictedDemand;
        private final double confidenceInterval;
        private final String confidenceLevel;

        public ForecastResult(String productCategory, String region, double predictedDemand,
                              double confidenceInterval, String confidenceLevel) {
            this.productCategory = productCategory;
            this.region = region;
            this.predictedDemand = predictedDemand;
            this.confidenceInterval = confidenceInterval;
            this.confidenceLevel = confidenceLevel;
        }

        // Getters
        public String getProductCategory() { return productCategory; }
        public String getRegion() { return region; }
        public double getPredictedDemand() { return predictedDemand; }
        public double getConfidenceInterval() { return confidenceInterval; }
        public String getConfidenceLevel() { return confidenceLevel; }
    }

    public static class SmartMatchResult {
        private final Product product;
        private final double score;

        public SmartMatchResult(Product product, double score) {
            this.product = product;
            this.score = score;
        }

        public Product getProduct() { return product; }
        public double getScore() { return score; }
    }
}
