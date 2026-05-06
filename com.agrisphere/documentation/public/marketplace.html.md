# marketplace.html

## Source Code
```html
<!-- [Head, Sidebar, and Marketplace Styles] -->
<main class="main-content">
    <div class="search-container">
        <input type="text" id="searchInput" class="search-input" placeholder="...">
    </div>

    <div id="categoryFilters">
        <!-- [Pills for Coffee, Fruits, Grains, etc.] -->
    </div>

    <div id="productGrid" class="product-grid">
        <!-- Dinamically loaded product cards -->
    </div>
</main>

<div id="orderModal" style="display:none;">
    <!-- [Order quantity and shipping address form] -->
</div>

<div id="paymentModal" style="display:none;">
    <!-- [Cross-continent fee breakdown and payment method selection] -->
</div>

<script src="js/app.js"></script>
<script>
    // [Marketplace loading, Order flow, and Payment processing logic...]
</script>
```

## Important Parts & Notes
- **Dynamic Catalogue**: Fetches all available products from the API and renders them as interactive cards with real-time stock status.
- **Advanced Flow**: Implements a multi-step checkout:
    1. **Product Selection**: browsing the grid.
    2. **Order Details**: specifying quantity and address in a modal.
    3. **Secure Payment**: calculating cross-continent fees (5%) and selecting a payment method (Card, Mobile, Bank).
- **SME Integration**: Features a "Add to SME Inventory" button on every product card, allowing businesses to restock their local inventory directly from the global marketplace.
- **Search & Filter**: Includes a search bar and category pills for rapid product discovery.
