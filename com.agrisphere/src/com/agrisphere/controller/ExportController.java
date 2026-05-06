package com.agrisphere.controller;

import com.agrisphere.model.DocumentType;
import com.agrisphere.model.ExportDocument;
import com.agrisphere.service.ExportService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExportController extends BaseController {
    private final ExportService exportService;

    public ExportController(ExportService exportService) {
        this.exportService = exportService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/documents") && params.containsKey("orderId")) {
            Long orderId = Long.parseLong(params.get("orderId"));
            List<ExportDocument> documents = exportService.getExportDocumentsForOrder(orderId);
            sendResponse(exchange, 200, gson.toJson(documents));
        } else if (path.endsWith("/required-docs")) {
            String productCategory = params.get("category");
            String origin = params.get("origin");
            String destination = params.get("destination");
            List<String> requiredDocs = exportService.getRequiredDocuments(productCategory, origin, destination);
            Map<String, Object> response = new HashMap<>();
            response.put("requiredDocuments", requiredDocs);
            sendResponse(exchange, 200, gson.toJson(response));
        } else if (path.endsWith("/compliance")) {
            String origin = params.get("origin");
            String destination = params.get("destination");
            Map<String, Object> checklist = exportService.getExportComplianceChecklist(origin, destination);
            sendResponse(exchange, 200, gson.toJson(checklist));
        } else if (path.endsWith("/verify")) {
            String documentNumber = params.get("documentNumber");
            String verificationCode = params.get("code");
            boolean isValid = exportService.verifyDocument(documentNumber, verificationCode);
            Map<String, Object> response = new HashMap<>();
            response.put("verified", isValid);
            sendResponse(exchange, 200, gson.toJson(response));
        } else if (path.endsWith("/export/invoice")) {
            try {
                Long orderId = params.containsKey("orderId") ? Long.parseLong(params.get("orderId")) : 1000L;
                String buyer = params.getOrDefault("buyer", "Global Buyer Inc.");
                double amount = params.containsKey("amount") ? Double.parseDouble(params.get("amount")) : 50000.00;

                com.agrisphere.service.PDFDocumentService pdfService = new com.agrisphere.service.PDFDocumentService();
                byte[] pdfBytes = pdfService.generateCommercialInvoice(orderId, buyer, amount);
                sendPdfResponse(exchange, "Invoice_" + orderId + ".pdf", pdfBytes);
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        } else if (path.endsWith("/export/checklist")) {
            try {
                String exporter = params.getOrDefault("exporter", "AgriSphere Supplier");
                String region = params.getOrDefault("region", "Global");

                com.agrisphere.service.PDFDocumentService pdfService = new com.agrisphere.service.PDFDocumentService();
                byte[] pdfBytes = pdfService.generateComplianceChecklist(exporter, region);
                sendPdfResponse(exchange, "Compliance_" + region + ".pdf", pdfBytes);
            } catch (Exception e) {
                sendResponse(exchange, 500, "{\"error\":\"" + e.getMessage() + "\"}");
            }
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    private void sendPdfResponse(HttpExchange exchange, String filename, byte[] pdfBytes) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/pdf");
        exchange.getResponseHeaders().set("Content-Disposition", "attachment; filename=\"" + filename + "\"");
        exchange.sendResponseHeaders(200, pdfBytes.length);
        try (java.io.OutputStream os = exchange.getResponseBody()) {
            os.write(pdfBytes);
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/documents")) {
            GenerateDocumentRequest request = parseBody(exchange, GenerateDocumentRequest.class);
            ExportDocument document = exportService.generateExportDocument(
                    request.orderId, request.documentType, request.data
            );
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("documentNumber", document.getDocumentNumber());
            response.put("verificationCode", document.getVerificationCodes().get(0));
            sendResponse(exchange, 201, gson.toJson(response));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePut(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/documents/status")) {
            Long orderId = Long.parseLong(params.get("orderId"));
            DocumentType documentType = DocumentType.valueOf(params.get("documentType"));
            String status = params.get("status");
            ExportDocument document = exportService.updateDocumentStatus(orderId, documentType, status);
            sendResponse(exchange, 200, gson.toJson(document));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handleDelete(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    private static class GenerateDocumentRequest {
        Long orderId;
        DocumentType documentType;
        Map<String, Object> data;
    }
}
