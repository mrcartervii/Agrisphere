# AIDemandForecastService.java

## Source Code
```java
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

    // [Private helper methods for calculation...]

    public List<SmartMatchResult> smartMatchFarmersToBuyers(Long buyerId, int limit) {
        // [Matching logic...]
    }
}
```

## Important Parts & Notes
- **Predictive Analytics**: This service is the intelligence hub of AgriSphere. It uses historical `Order` data to forecast future demand, helping farmers decide what to plant.
- **Seasonality Logic**: `calculateSeasonalityFactor` contains a hardcoded mapping of peaks for different crop categories (e.g., seeds peak in March/April, livestock in December).
- **Smart Matching**: `smartMatchFarmersToBuyers` uses a weighted scoring algorithm to recommend products to buyers based on price, quality grade, organic status, and freshness.
- **Statistical approach**: Uses standard deviation to calculate a `confidenceInterval` (95% confidence) for its forecasts.
