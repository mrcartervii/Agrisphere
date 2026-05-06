package com.agrisphere.model;

import java.time.LocalDateTime;

public class ShipmentEvent {
    private LocalDateTime timestamp;
    private String location;
    private String status;
    private String description;
    private String handler;

    public ShipmentEvent() {}

    public ShipmentEvent(String location, String status, String description, String handler) {
        this.timestamp = LocalDateTime.now();
        this.location = location;
        this.status = status;
        this.description = description;
        this.handler = handler;
    }

    // Getters and Setters
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getHandler() { return handler; }
    public void setHandler(String handler) { this.handler = handler; }
}
