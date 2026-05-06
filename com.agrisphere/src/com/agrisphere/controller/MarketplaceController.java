package com.agrisphere.controller;

import com.agrisphere.model.*;
import com.agrisphere.service.MarketplaceService;
import com.agrisphere.service.UserService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MarketplaceController extends BaseController {
    private final MarketplaceService marketplaceService;
    private final UserService userService;

    public MarketplaceController(MarketplaceService marketplaceService, UserService userService) {
        this.marketplaceService = marketplaceService;
        this.userService = userService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/products")) {
            if (params.containsKey("id")) {
                Long productId = Long.parseLong(params.get("id"));
                marketplaceService.getOrder(productId).ifPresentOrElse(
                        product -> {
                            try {
                                sendResponse(exchange, 200, gson.toJson(product));
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        },
                        () -> {
                            try {
                                sendResponse(exchange, 404, "{\"error\":\"Product not found\"}");
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                );
            } else {
                List<Product> products = marketplaceService.getAllAvailableProducts();
                sendResponse(exchange, 200, gson.toJson(products));
            }
        } else if (path.endsWith("/search")) {
            String keyword = params.get("keyword");
            String category = params.get("category");
            String country = params.get("country");
            Double minPrice = params.containsKey("minPrice") ? Double.parseDouble(params.get("minPrice")) : null;
            Double maxPrice = params.containsKey("maxPrice") ? Double.parseDouble(params.get("maxPrice")) : null;

            List<Product> results = marketplaceService.searchProducts(keyword, category, country, minPrice, maxPrice);
            sendResponse(exchange, 200, gson.toJson(results));
        } else if (path.endsWith("/orders") && params.containsKey("buyerId")) {
            Long buyerId = Long.parseLong(params.get("buyerId"));
            List<Order> orders = marketplaceService.getBuyerOrders(buyerId);
            sendResponse(exchange, 200, gson.toJson(orders));
        } else if (path.endsWith("/seller-orders") && params.containsKey("sellerId")) {
            Long sellerId = Long.parseLong(params.get("sellerId"));
            List<Order> orders = marketplaceService.getSellerOrders(sellerId);
            sendResponse(exchange, 200, gson.toJson(orders));
        } else if (path.endsWith("/recommendations") && params.containsKey("userId")) {
            Long userId = Long.parseLong(params.get("userId"));
            int limit = params.containsKey("limit") ? Integer.parseInt(params.get("limit")) : 10;
            List<Product> recommendations = marketplaceService.getRecommendations(userId, limit);
            sendResponse(exchange, 200, gson.toJson(recommendations));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/products")) {
            Product product = parseBody(exchange, Product.class);
            Product saved = marketplaceService.listProduct(product);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("productId", saved.getId());
            response.put("message", "Product listed successfully");
            sendResponse(exchange, 201, gson.toJson(response));
        } else if (path.endsWith("/orders")) {
            CreateOrderRequest request = parseBody(exchange, CreateOrderRequest.class);
            Order order = marketplaceService.createOrder(
                    request.buyerId, request.sellerId, request.items, request.shippingAddress
            );
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("orderId", order.getId());
            response.put("totalAmount", order.getTotalAmount());
            response.put("commissionAmount", order.getCommissionAmount());
            response.put("message", "Order created successfully");
            sendResponse(exchange, 201, gson.toJson(response));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePut(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/orders/status") && params.containsKey("orderId")) {
            Long orderId = Long.parseLong(params.get("orderId"));
            OrderStatus status = OrderStatus.valueOf(params.get("status"));
            Order updated = marketplaceService.updateOrderStatus(orderId, status);
            sendResponse(exchange, 200, gson.toJson(updated));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handleDelete(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    private static class CreateOrderRequest {
        Long buyerId;
        Long sellerId;
        List<OrderItem> items;
        String shippingAddress;
    }
}
