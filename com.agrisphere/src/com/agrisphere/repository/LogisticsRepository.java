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

    public Optional<LogisticsShipment> findById(Long id) {
        return Optional.ofNullable(shipments.get(id));
    }

    public Optional<LogisticsShipment> findByTrackingNumber(String trackingNumber) {
        return shipments.values().stream()
                .filter(s -> trackingNumber.equals(s.getTrackingNumber()))
                .findFirst();
    }

    public List<LogisticsShipment> findByOrderId(Long orderId) {
        return shipments.values().stream()
                .filter(s -> orderId.equals(s.getOrderId()))
                .collect(Collectors.toList());
    }

    public List<LogisticsShipment> findByStatus(ShipmentStatus status) {
        return shipments.values().stream()
                .filter(s -> s.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<LogisticsShipment> findAll() {
        return new ArrayList<>(shipments.values());
    }
}
