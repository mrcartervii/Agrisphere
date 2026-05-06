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

    // Getters and Setters
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public DocumentType getDocumentType() { return documentType; }
    public void setDocumentType(DocumentType documentType) { this.documentType = documentType; }
    public String getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(String documentNumber) { this.documentNumber = documentNumber; }
    public String getIssuingAuthority() { return issuingAuthority; }
    public void setIssuingAuthority(String issuingAuthority) { this.issuingAuthority = issuingAuthority; }
    public LocalDateTime getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDateTime issueDate) { this.issueDate = issueDate; }
    public LocalDateTime getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDateTime expiryDate) { this.expiryDate = expiryDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
    public Map<String, Object> getDocumentData() { return documentData; }
    public void setDocumentData(Map<String, Object> documentData) { this.documentData = documentData; }
    public List<String> getVerificationCodes() { return verificationCodes; }
    public void setVerificationCodes(List<String> verificationCodes) { this.verificationCodes = verificationCodes; }
}
