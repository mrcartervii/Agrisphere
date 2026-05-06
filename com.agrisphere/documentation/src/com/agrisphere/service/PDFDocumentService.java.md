# PDFDocumentService.java

## Source Code
```java
package com.agrisphere.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
// ... imports

public class PDFDocumentService {

    public byte[] generateCommercialInvoice(Long orderId, String buyerName, double totalAmount) throws IOException {
        // [PDFBox generation logic...]
    }

    public byte[] generateComplianceChecklist(String exporterName, String region) throws IOException {
        // [PDFBox generation logic...]
    }
}
```

## Important Parts & Notes
- **Document Generation**: Uses **Apache PDFBox** to programmatically build PDF documents for trade compliance.
- **Standardized Fonts**: Employs `Standard14Fonts.FontName.HELVETICA` for cross-platform compatibility without embedding custom fonts.
- **Binary Output**: Returns `byte[]`, allowing controllers to stream the PDF directly to the user's browser as a download.
- **Professional Templates**: Includes standard fields for Export Compliance, such as Phytosanitary and Cold Chain validation checkboxes.
