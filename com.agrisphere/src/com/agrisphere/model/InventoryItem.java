package com.agrisphere.model;

import java.time.LocalDateTime;

public class InventoryItem extends BaseEntity {
    private Long businessId;
    private Long productId;
    private String productName;
    private double quantityOnHand;
    private double quantityReserved;
    private double quantityOrdered;
    private String unit;
    private double reorderPoint;
    private double reorderQuantity;
    private String storageLocation;
    private String batchNumber;
    private LocalDateTime expiryDate;
    private double unitCost;
    private String currency;

    public InventoryItem() {
        super();
        this.quantityOnHand = 0;
        this.quantityReserved = 0;
        this.quantityOrdered = 0;
    }

    public double getAvailableQuantity() {
        return quantityOnHand - quantityReserved;
    }

    public boolean needsReorder() {
        return getAvailableQuantity() <= reorderPoint;
    }

    // Getters and Setters
    public Long getBusinessId() { return businessId; }
    public void setBusinessId(Long businessId) { this.businessId = businessId; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public double getQuantityOnHand() { return quantityOnHand; }
    public void setQuantityOnHand(double quantityOnHand) { this.quantityOnHand = quantityOnHand; }
    public double getQuantityReserved() { return quantityReserved; }
    public void setQuantityReserved(double quantityReserved) { this.quantityReserved = quantityReserved; }
    public double getQuantityOrdered() { return quantityOrdered; }
    public void setQuantityOrdered(double quantityOrdered) { this.quantityOrdered = quantityOrdered; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public double getReorderPoint() { return reorderPoint; }
    public void setReorderPoint(double reorderPoint) { this.reorderPoint = reorderPoint; }
    public double getReorderQuantity() { return reorderQuantity; }
    public void setReorderQuantity(double reorderQuantity) { this.reorderQuantity = reorderQuantity; }
    public String getStorageLocation() { return storageLocation; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
    public String getBatchNumber() { return batchNumber; }
    public void setBatchNumber(String batchNumber) { this.batchNumber = batchNumber; }
    public LocalDateTime getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDateTime expiryDate) { this.expiryDate = expiryDate; }
    public double getUnitCost() { return unitCost; }
    public void setUnitCost(double unitCost) { this.unitCost = unitCost; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
