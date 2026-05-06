package com.agrisphere.controller;

import com.agrisphere.model.LogisticsShipment;
import com.agrisphere.model.ShipmentStatus;
import com.agrisphere.service.LogisticsService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class LogisticsController extends BaseController {
    private final LogisticsService logisticsService;

    public LogisticsController(LogisticsService logisticsService) {
        this.logisticsService = logisticsService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/track")) {
            String trackingNumber = params.get("trackingNumber");
            logisticsService.trackShipment(trackingNumber).ifPresentOrElse(
                    shipment -> {
                        try {
                            sendResponse(exchange, 200, gson.toJson(shipment));
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    },
                    () -> {
                        try {
                            sendResponse(exchange, 404, "{\"error\":\"Shipment not found\"}");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
            );
        } else if (path.endsWith("/shipments")) {
            List<LogisticsShipment> shipments = logisticsService.getAllShipments();
            sendResponse(exchange, 200, gson.toJson(shipments));
        } else if (path.endsWith("/cost")) {
            String origin = params.get("origin");
            String destination = params.get("destination");
            double weight = Double.parseDouble(params.get("weight"));
            boolean coldChain = Boolean.parseBoolean(params.get("coldChain"));
            double cost = logisticsService.calculateShippingCost(origin, destination, weight, coldChain);
            Map<String, Object> response = new HashMap<>();
            response.put("estimatedCost", cost);
            response.put("currency", "USD");
            sendResponse(exchange, 200, gson.toJson(response));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/shipments")) {
            CreateShipmentRequest request = parseBody(exchange, CreateShipmentRequest.class);
            LogisticsShipment shipment = logisticsService.createShipment(
                    request.orderId, request.origin, request.destination,
                    request.carrier, request.coldChain, request.temperatureMin, request.temperatureMax
            );
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("shipmentId", shipment.getId());
            response.put("trackingNumber", shipment.getTrackingNumber());
            sendResponse(exchange, 201, gson.toJson(response));
        } else if (path.endsWith("/events")) {
            AddEventRequest request = parseBody(exchange, AddEventRequest.class);
            LogisticsShipment shipment = logisticsService.addTrackingEvent(
                    request.shipmentId, request.location, request.status, request.description
            );
            sendResponse(exchange, 200, gson.toJson(shipment));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePut(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/shipments/status")) {
            Long shipmentId = Long.parseLong(params.get("shipmentId"));
            ShipmentStatus status = ShipmentStatus.valueOf(params.get("status"));
            String location = params.get("location");
            String description = params.get("description");
            LogisticsShipment updated = logisticsService.updateShipmentStatus(shipmentId, status, location, description);
            sendResponse(exchange, 200, gson.toJson(updated));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handleDelete(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    private static class CreateShipmentRequest {
        Long orderId;
        String origin;
        String destination;
        String carrier;
        boolean coldChain;
        Double temperatureMin;
        Double temperatureMax;
    }

    private static class AddEventRequest {
        Long shipmentId;
        String location;
        String status;
        String description;
    }
}
