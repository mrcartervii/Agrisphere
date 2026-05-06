# sme.html

## Source Code
```html
<div class="stats-grid">
    <div class="stat-card">
        <div class="stat-label">Stock Value</div>
        <div class="stat-value" id="smeStockValue">$0.00</div>
    </div>
    <!-- [Low Stock and Compliance kpis] -->
</div>

<div class="data-card">
    <h3 class="card-title">Inventory Management</h3>
    <table class="inventory-table">
        <!-- [Product, Quantity, Cost, Location, Status columns] -->
        <tbody id="inventoryBody"></tbody>
    </table>
</div>
```

## Important Parts & Notes
- **Business Operations View**: The primary portal for small businesses to monitor their physical assets.
- **Actionable Alerts**: Automatically identifies "Low Stock" items based on reorder points and applies a red warning badge.
- **Asset Valuation**: Integrates with the service layer to display the total monetary value of current warehouse holdings.
- **Operational CRUD**: Includes a "+ Add Item" modal to allow SMEs to register new local inventory manually.
