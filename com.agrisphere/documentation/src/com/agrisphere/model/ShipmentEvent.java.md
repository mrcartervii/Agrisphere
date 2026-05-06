# ShipmentEvent.java

## Source Code
```java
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

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Granular Tracking**: Represents a single "milestone" in a shipment's journey (e.g., "Arrived at Port of Mombasa").
- **Auditability**: Records the `handler` (person or entity) responsible for the status change.
- **Real-time Context**: Includes specific `location` and `timestamp` for every update.
