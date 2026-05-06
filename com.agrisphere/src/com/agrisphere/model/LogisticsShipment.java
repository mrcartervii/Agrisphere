package com.agrisphere.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LogisticsShipment extends BaseEntity {
    private Long orderId;
    private String trackingNumber;
    private String carrier;
    private String origin;
    private String destination;
    private String containerNumber;
    private ShipmentStatus status;
    private String shipmentType;
    private boolean coldChain;
    private double temperatureMin;
    private double temperatureMax;
    private List<ShipmentEvent> events = new ArrayList<>();
    private LocalDateTime estimatedArrival;
    private LocalDateTime actualArrival;
    private double cost;
    private String currency;
    private Map<String, Object> customsDocuments = new HashMap<>();

    public LogisticsShipment() {
        super();
        this.status = ShipmentStatus.PENDING;
        this.coldChain = false;
    }

    // Getters and Setters
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public String getContainerNumber() { return containerNumber; }
    public void setContainerNumber(String containerNumber) { this.containerNumber = containerNumber; }
    public ShipmentStatus getStatus() { return status; }
    public void setStatus(ShipmentStatus status) { this.status = status; }
    public String getShipmentType() { return shipmentType; }
    public void setShipmentType(String shipmentType) { this.shipmentType = shipmentType; }
    public boolean isColdChain() { return coldChain; }
    public void setColdChain(boolean coldChain) { this.coldChain = coldChain; }
    public double getTemperatureMin() { return temperatureMin; }
    public void setTemperatureMin(double temperatureMin) { this.temperatureMin = temperatureMin; }
    public double getTemperatureMax() { return temperatureMax; }
    public void setTemperatureMax(double temperatureMax) { this.temperatureMax = temperatureMax; }
    public List<ShipmentEvent> getEvents() { return events; }
    public void setEvents(List<ShipmentEvent> events) { this.events = events; }
    public LocalDateTime getEstimatedArrival() { return estimatedArrival; }
    public void setEstimatedArrival(LocalDateTime estimatedArrival) { this.estimatedArrival = estimatedArrival; }
    public LocalDateTime getActualArrival() { return actualArrival; }
    public void setActualArrival(LocalDateTime actualArrival) { this.actualArrival = actualArrival; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public Map<String, Object> getCustomsDocuments() { return customsDocuments; }
    public void setCustomsDocuments(Map<String, Object> customsDocuments) { this.customsDocuments = customsDocuments; }
}
