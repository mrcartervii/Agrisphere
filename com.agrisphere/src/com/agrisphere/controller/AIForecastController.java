package com.agrisphere.controller;

import com.agrisphere.service.AIDemandForecastService;
import com.agrisphere.service.AIDemandForecastService.ForecastResult;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.util.Map;

public class AIForecastController extends BaseController {
    private final AIDemandForecastService forecastService;

    public AIForecastController(AIDemandForecastService forecastService) {
        this.forecastService = forecastService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/predict")) {
            String category = params.getOrDefault("category", "Fruits");
            String region = params.getOrDefault("region", "Global");
            int days = params.containsKey("days") ? Integer.parseInt(params.get("days")) : 30;

            ForecastResult result = forecastService.forecastDemand(category, region, days);
            sendResponse(exchange, 200, gson.toJson(result));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
    }

    @Override
    protected void handlePut(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
    }

    @Override
    protected void handleDelete(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 405, "{\"error\":\"Method not allowed\"}");
    }
}
