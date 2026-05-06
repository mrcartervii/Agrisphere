# LogisticsRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class LogisticsRepository {
    private final Map<Long, LogisticsShipment> shipments = new ConcurrentHashMap<>();

    public LogisticsShipment save(LogisticsShipment shipment) {
        shipments.put(shipment.getId(), shipment);
        return shipment;
    }

    public Optional<LogisticsShipment> findByTrackingNumber(String trackingNumber) {
        return shipments.values().stream()
                .filter(s -> trackingNumber.equals(s.getTrackingNumber()))
                .findFirst();
    }

    // [Other search methods...]
}
```

## Important Parts & Notes
- **Tracking Support**: The `findByTrackingNumber()` method is central to the global cargo tracking feature, allowing users to find their shipment details using a standard carrier code.
- **Relational Lookups**: `findByOrderId()` allows the platform to link a marketplace order directly to its logistical movement.
- **Status Monitoring**: `findByStatus()` enables logistics providers to see all shipments in a specific state (e.g., `IN_TRANSIT` or `AT_CUSTOMS`).
