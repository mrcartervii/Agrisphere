# MarketplaceController.java

## Source Code
```java
package com.agrisphere.controller;

import com.agrisphere.model.*;
import com.agrisphere.service.MarketplaceService;
import com.agrisphere.service.UserService;
import com.sun.net.httpserver.HttpExchange;
// ... imports

public class MarketplaceController extends BaseController {
    private final MarketplaceService marketplaceService;

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/products")) {
            // [Catalog and product detail...]
        } else if (path.endsWith("/search")) {
            // [Advanced filtering search...]
        }
        // ...
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        // [Listing products and creating orders...]
    }
}
```

## Important Parts & Notes
- **Commerce Entry Point**: The primary controller for the marketplace, handling catalog browsing, advanced search, and order creation.
- **Role-specific Views**: endpoints like `/orders` (buyer perspective) and `/seller-orders` provide role-tailored transaction histories.
- **Personalization**: The `/recommendations` endpoint leverages the service layer to suggest products to logged-in users.
- **Inventory Integration**: when an order is created (`POST /orders`), this controller delegates to the service which in turn handles inventory deductions.
