package com.agrisphere.controller;

import com.agrisphere.model.FinancialTransaction;
import com.agrisphere.service.PaymentService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.util.Map;

public class PaymentController extends BaseController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/process")) {
            ProcessPaymentRequest req = parseBody(exchange, ProcessPaymentRequest.class);
            Long userId = getAuthUserId(exchange);
            if (userId == null) {
                sendResponse(exchange, 401, "{\"error\":\"Unauthorized\"}");
                return;
            }
            FinancialTransaction tx = paymentService.processPayment(req.orderId, userId, req.amount, req.buyerContinent, req.sellerContinent, req.paymentMethod);
            sendResponse(exchange, 201, gson.toJson(tx));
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

    private static class ProcessPaymentRequest {
        Long orderId;
        double amount;
        String buyerContinent;
        String sellerContinent;
        String paymentMethod;
    }
}
