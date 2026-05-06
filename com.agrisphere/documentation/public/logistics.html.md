# logistics.html

## Source Code
```html
<!-- [Sidebar and Logistics Styles] -->
<div class="stats-grid">
    <div class="stat-card">
        <div class="stat-label">Active Shipments</div>
        <div class="stat-value" id="activeShipments">0</div>
    </div>
    <!-- [Other logistics KPIs] -->
</div>

<div id="shipmentContainer">
    <!-- Dinamically loaded shipment history cards -->
</div>
```

## Important Parts & Notes
- **Global Supply Chain Visibility**: Displays a master list of all logistical movements on the platform.
- **Route Visualization**: Uses a unique `route-visual` CSS component to show the journey from origin to destination (e.g., Kenya 🚢 Amsterdam).
- **Deep Tracking**: Each shipment card includes a `timeline` of events, pulling granular data like "BOOKED", "IN_TRANSIT", or "AT_CUSTOMS" from the API.
- **Dynamic Arrival Status**: Automatically colors status pills based on whether the shipment is "Delivered" or "In Transit".
