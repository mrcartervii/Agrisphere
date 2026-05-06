package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import java.time.LocalDateTime;
import java.util.*;

public class ExportService {
    private final OrderRepository orderRepository;
    private final Map<Long, List<ExportDocument>> exportDocuments = new HashMap<>();
    private int documentCounter = 1000;

    public ExportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public ExportDocument generateExportDocument(Long orderId, DocumentType documentType, Map<String, Object> data) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        ExportDocument document = new ExportDocument();
        document.setOrderId(orderId);
        document.setUserId(order.getSellerId());
        document.setDocumentType(documentType);
        document.setDocumentNumber(generateDocumentNumber(documentType));
        document.setIssueDate(LocalDateTime.now());
        document.setDocumentData(data);
        document.setStatus("GENERATED");

        // Generate verification code
        String verificationCode = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        document.getVerificationCodes().add(verificationCode);

        exportDocuments.computeIfAbsent(orderId, k -> new ArrayList<>()).add(document);

        return document;
    }

    private String generateDocumentNumber(DocumentType documentType) {
        String prefix = switch (documentType) {
            case INVOICE -> "INV";
            case PACKING_LIST -> "PL";
            case CERTIFICATE_OF_ORIGIN -> "CO";
            case PHYTOSANITARY_CERTIFICATE -> "PC";
            case BILL_OF_LADING -> "BL";
            default -> "DOC";
        };
        return prefix + (++documentCounter) + "/" + LocalDateTime.now().getYear();
    }

    public List<ExportDocument> getExportDocumentsForOrder(Long orderId) {
        return exportDocuments.getOrDefault(orderId, new ArrayList<>());
    }

    public boolean verifyDocument(String documentNumber, String verificationCode) {
        for (List<ExportDocument> docs : exportDocuments.values()) {
            for (ExportDocument doc : docs) {
                if (doc.getDocumentNumber().equals(documentNumber) &&
                        doc.getVerificationCodes().contains(verificationCode)) {
                    return true;
                }
            }
        }
        return false;
    }

    public ExportDocument updateDocumentStatus(Long orderId, DocumentType documentType, String status) {
        List<ExportDocument> docs = exportDocuments.get(orderId);
        if (docs != null) {
            for (ExportDocument doc : docs) {
                if (doc.getDocumentType() == documentType) {
                    doc.setStatus(status);
                    doc.setUpdatedAt(LocalDateTime.now());
                    return doc;
                }
            }
        }
        throw new IllegalArgumentException("Document not found");
    }

    public List<String> getRequiredDocuments(String productCategory, String originCountry, String destinationCountry) {
        List<String> requiredDocs = new ArrayList<>();

        // Basic documents always required
        requiredDocs.add("INVOICE");
        requiredDocs.add("PACKING_LIST");

        // Category-specific documents
        if ("fresh_produce".equals(productCategory) || "fruits".equals(productCategory)) {
            requiredDocs.add("PHYTOSANITARY_CERTIFICATE");
        }

        // Country-specific requirements
        if (destinationCountry.equals("EU") || destinationCountry.equals("USA")) {
            requiredDocs.add("CERTIFICATE_OF_ORIGIN");
        }

        return requiredDocs;
    }

    public Map<String, Object> getExportComplianceChecklist(String originCountry, String destinationCountry) {
        Map<String, Object> checklist = new HashMap<>();
        checklist.put("exportLicenseRequired", !originCountry.equals(destinationCountry));
        checklist.put("customsDeclarationRequired", true);
        checklist.put("insuranceRequired", true);
        checklist.put("labelingRequirements", getLabelingRequirements(destinationCountry));
        checklist.put("restrictedItems", getRestrictedItems(originCountry, destinationCountry));
        return checklist;
    }

    private String getLabelingRequirements(String country) {
        return switch (country) {
            case "EU" -> "EU organic certification required, multilingual labels";
            case "USA" -> "FDA compliance, English labels with nutrition facts";
            case "China" -> "Chinese language labels, GB standards";
            default -> "Standard international labeling";
        };
    }

    private List<String> getRestrictedItems(String origin, String destination) {
        // Simplified - in production, use actual trade restriction database
        return new ArrayList<>();
    }
}
