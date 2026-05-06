# LogisticsShipment.java

## Source Code
```java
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

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Cold Chain Support**: critical for perishable agriculture; tracks `coldChain` flag and temperature thresholds.
- **Event Log**: Maintains a history of `ShipmentEvent` objects to provide a full tracking trail.
- **Customs**: `customsDocuments` map stores requirements for international shipping.
- **Identifiers**: Tracks `containerNumber` for ocean freight monitoring.
