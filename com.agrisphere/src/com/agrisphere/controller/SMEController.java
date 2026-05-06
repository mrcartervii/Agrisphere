package com.agrisphere.controller;

import com.agrisphere.model.InventoryItem;
import com.agrisphere.service.SMEService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SMEController extends BaseController {
    private final SMEService smeService;

    public SMEController(SMEService smeService) {
        this.smeService = smeService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/inventory") && params.containsKey("businessId")) {
            Long businessId = Long.parseLong(params.get("businessId"));
            List<InventoryItem> inventory = smeService.getInventoryReport(businessId);
            sendResponse(exchange, 200, gson.toJson(inventory));
        } else if (path.endsWith("/low-stock") && params.containsKey("businessId")) {
            Long businessId = Long.parseLong(params.get("businessId"));
            List<InventoryItem> lowStock = smeService.getLowStockAlert(businessId);
            sendResponse(exchange, 200, gson.toJson(lowStock));
        } else if (path.endsWith("/dashboard") && params.containsKey("businessId")) {
            Long businessId = Long.parseLong(params.get("businessId"));
            Map<String, Object> dashboard = smeService.getBusinessDashboard(businessId);
            sendResponse(exchange, 200, gson.toJson(dashboard));
        } else if (path.endsWith("/inventory-value") && params.containsKey("businessId")) {
            Long businessId = Long.parseLong(params.get("businessId"));
            double value = smeService.getInventoryValue(businessId);
            Map<String, Object> response = new HashMap<>();
            response.put("totalInventoryValue", value);
            response.put("currency", "USD");
            sendResponse(exchange, 200, gson.toJson(response));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/inventory")) {
            InventoryItem item = parseBody(exchange, InventoryItem.class);
            InventoryItem saved = smeService.addInventoryItem(item);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("inventoryId", saved.getId());
            sendResponse(exchange, 201, gson.toJson(response));
        } else if (path.endsWith("/inventory/adjust")) {
            AdjustInventoryRequest request = parseBody(exchange, AdjustInventoryRequest.class);
            InventoryItem updated = smeService.updateInventory(
                    request.businessId, request.productId, request.quantity, request.isAddition
            );
            sendResponse(exchange, 200, gson.toJson(updated));
        } else if (path.endsWith("/inventory/reserve")) {
            ReserveInventoryRequest request = parseBody(exchange, ReserveInventoryRequest.class);
            InventoryItem updated = smeService.reserveInventory(
                    request.businessId, request.productId, request.quantity
            );
            sendResponse(exchange, 200, gson.toJson(updated));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePut(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    @Override
    protected void handleDelete(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    private static class AdjustInventoryRequest {
        Long businessId;
        Long productId;
        double quantity;
        boolean isAddition;
    }

    private static class ReserveInventoryRequest {
        Long businessId;
        Long productId;
        double quantity;
    }
}
