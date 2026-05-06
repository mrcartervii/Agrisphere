# DocumentType.java

## Source Code
```java
package com.agrisphere.model;

public enum DocumentType {
    INVOICE, PACKING_LIST, CERTIFICATE_OF_ORIGIN, PHYTOSANITARY_CERTIFICATE,
    BILL_OF_LADING, INSURANCE_CERTIFICATE, CUSTOMS_DECLARATION, EXPORT_LICENSE
}
```

## Important Parts & Notes
- **Global Trade Compliance**: Lists essential documents for agricultural exports (e.g., `PHYTOSANITARY_CERTIFICATE`).
- **PDF Generation**: `PDFDocumentService` uses this enum to determine the template/structure of generated documents.
