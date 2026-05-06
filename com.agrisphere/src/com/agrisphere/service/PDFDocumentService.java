package com.agrisphere.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;

public class PDFDocumentService {

    public byte[] generateCommercialInvoice(Long orderId, String buyerName, double totalAmount) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                // We use standard Helvetica font built into PDFBox 3.0
                contentStream.setFont(new PDType1Font(org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName.HELVETICA_BOLD), 24);
                contentStream.newLineAtOffset(100, 700);
                contentStream.showText("AgriSphere Commercial Invoice");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(new PDType1Font(org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName.HELVETICA), 14);
                contentStream.newLineAtOffset(100, 650);
                contentStream.showText("Date: " + LocalDateTime.now().toString());
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("Order ID: " + orderId);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("Buyer: " + buyerName);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("Total Amount Due: $" + String.format("%.2f", totalAmount));
                contentStream.newLineAtOffset(0, -50);
                contentStream.showText("Thank you for trading globally with AgriSphere.");
                contentStream.endText();
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        }
    }

    public byte[] generateComplianceChecklist(String exporterName, String region) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(new PDType1Font(org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName.HELVETICA_BOLD), 20);
                contentStream.newLineAtOffset(100, 700);
                contentStream.showText("Export Compliance Checklist");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(new PDType1Font(org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName.HELVETICA), 12);
                contentStream.newLineAtOffset(100, 650);
                contentStream.showText("Exporter: " + exporterName);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("Region: " + region);
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("[ ] Phytosanitary Certificate Secured");
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("[ ] Customs Declaration Filed");
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("[ ] Bill of Lading Generated");
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("[ ] Cold Chain Validation Passed");
                contentStream.endText();
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        }
    }
}
