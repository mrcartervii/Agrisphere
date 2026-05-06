# ExportDocument.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExportDocument extends BaseEntity {
    private Long orderId;
    private Long userId;
    private DocumentType documentType;
    private String documentNumber;
    private String issuingAuthority;
    private LocalDateTime issueDate;
    private LocalDateTime expiryDate;
    private String status;
    private String fileUrl;
    private Map<String, Object> documentData = new HashMap<>();
    private List<String> verificationCodes = new ArrayList<>();

    public ExportDocument() {
        super();
        this.status = "DRAFT";
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Compliance Integration**: Tracks `issuingAuthority` and `expiryDate` for critical trade documents.
- **Verification**: `verificationCodes` support digital signatures or blockchain-based verification (IPFS/NFT) mentioned in project goals.
- **Payload**: `documentData` map allows storing structure-specific fields for different `DocumentType`s.
