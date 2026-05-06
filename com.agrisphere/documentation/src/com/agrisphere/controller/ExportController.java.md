# ExportController.java

## Source Code
```java
package com.agrisphere.controller;

import com.agrisphere.model.DocumentType;
import com.agrisphere.model.ExportDocument;
import com.agrisphere.service.ExportService;
import com.sun.net.httpserver.HttpExchange;
// ... imports

public class ExportController extends BaseController {
    private final ExportService exportService;

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/documents") && params.containsKey("orderId")) {
            // [Fetch docs...]
        } else if (path.endsWith("/export/invoice")) {
            // [PDF stream generation...]
            sendPdfResponse(exchange, "Invoice_" + orderId + ".pdf", pdfBytes);
        }
        // ...
    }

    // [POST/PUT handlers...]
}
```

## Important Parts & Notes
- **Compliance API**: Exposes endpoints for identifying required documents, checking compliance checklists, and verifying digital documents.
- **PDF Streaming**: Routes to `/export/invoice` and `/export/checklist` dynamically generate and stream PDF files using the `PDFDocumentService`.
- **Response Headers**: `sendPdfResponse` explicitly sets `application/pdf` content type and `attachment` disposition to trigger browser downloads.
- **Document Management**: Handles the creation (`POST /documents`) and status updates (`PUT /documents/status`) for international trade paperwork.
