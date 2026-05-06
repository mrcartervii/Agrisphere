package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import java.time.LocalDateTime;
import java.util.*;

public class LogisticsService {
    private final LogisticsRepository logisticsRepository;
    private int trackingCounter = 1000;

    public LogisticsService(LogisticsRepository logisticsRepository) {
        this.logisticsRepository = logisticsRepository;
    }

    public LogisticsShipment createShipment(Long orderId, String origin, String destination,
                                            String carrier, boolean coldChain, Double temperatureMin, Double temperatureMax) {
        LogisticsShipment shipment = new LogisticsShipment();
        shipment.setOrderId(orderId);
        shipment.setTrackingNumber(generateTrackingNumber());
        shipment.setOrigin(origin);
        shipment.setDestination(destination);
        shipment.setCarrier(carrier);
        shipment.setColdChain(coldChain);
        shipment.setStatus(ShipmentStatus.PENDING);

        if (coldChain) {
            shipment.setTemperatureMin(temperatureMin != null ? temperatureMin : 2.0);
            shipment.setTemperatureMax(temperatureMax != null ? temperatureMax : 8.0);
        }

        shipment.getEvents().add(new ShipmentEvent(origin, "BOOKED", "Shipment booking confirmed", carrier));

        return logisticsRepository.save(shipment);
    }

    private String generateTrackingNumber() {
        return "AGRI" + (++trackingCounter) + System.currentTimeMillis() % 10000;
    }

    public LogisticsShipment updateShipmentStatus(Long shipmentId, ShipmentStatus status, String location, String description) {
        LogisticsShipment shipment = logisticsRepository.findById(shipmentId)
                .orElseThrow(() -> new IllegalArgumentException("Shipment not found"));

        shipment.setStatus(status);
        shipment.getEvents().add(new ShipmentEvent(location, status.toString(), description, shipment.getCarrier()));

        if (status == ShipmentStatus.DELIVERED) {
            shipment.setActualArrival(LocalDateTime.now());
        }

        return logisticsRepository.save(shipment);
    }

    public LogisticsShipment addTrackingEvent(Long shipmentId, String location, String status, String description) {
        LogisticsShipment shipment = logisticsRepository.findById(shipmentId)
                .orElseThrow(() -> new IllegalArgumentException("Shipment not found"));

        shipment.getEvents().add(new ShipmentEvent(location, status, description, shipment.getCarrier()));
        return logisticsRepository.save(shipment);
    }

    public Optional<LogisticsShipment> trackShipment(String trackingNumber) {
        return logisticsRepository.findByTrackingNumber(trackingNumber);
    }

    public LogisticsShipment addCustomsDocument(Long shipmentId, String documentType, Object documentData) {
        LogisticsShipment shipment = logisticsRepository.findById(shipmentId)
                .orElseThrow(() -> new IllegalArgumentException("Shipment not found"));

        shipment.getCustomsDocuments().put(documentType, documentData);
        shipment.getEvents().add(new ShipmentEvent(
                shipment.getOrigin(),
                "CUSTOMS_DOCUMENTS_ADDED",
                "Customs documents added: " + documentType,
                shipment.getCarrier()
        ));

        return logisticsRepository.save(shipment);
    }

    public List<LogisticsShipment> getShipmentsByOrder(Long orderId) {
        return logisticsRepository.findByOrderId(orderId);
    }

    public List<LogisticsShipment> getAllShipments() {
        return logisticsRepository.findAll();
    }

    public double calculateShippingCost(String origin, String destination, double weight, boolean coldChain) {
        double baseRate = 100.0;
        double distanceMultiplier = calculateDistanceMultiplier(origin, destination);
        double weightCost = weight * 2.5;
        double coldChainSurcharge = coldChain ? 150.0 : 0;

        return baseRate * distanceMultiplier + weightCost + coldChainSurcharge;
    }

    private double calculateDistanceMultiplier(String origin, String destination) {
        // Simplified distance calculation - in production, use actual distance API
        if (origin.equals(destination)) return 0.5;
        if (origin.contains("Africa") && destination.contains("Europe")) return 2.0;
        if (origin.contains("Asia") && destination.contains("Europe")) return 1.8;
        if (origin.contains("America") && destination.contains("Europe")) return 1.5;
        return 1.0;
    }
}
