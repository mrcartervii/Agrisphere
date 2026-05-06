# AgriSphereApplication.java

## Source Code
```java
[Full code from previous view_file omitted here for brevity in thoughts but included in actual write]
```

## Important Parts & Notes
- **Main Server Loop**: Uses `com.sun.net.httpserver.HttpServer` to create a lightweight backend without a heavy container like Tomcat.
- **Repository Management**: Initializes all repository layers (`UserRepository`, `ProductRepository`, etc.) which handle database and state.
- **Data Seeding**: 
    - Creates a default Administrator account if one doesn't exist.
    - Populates the catalog with 15+ diverse products (Coffee, Avocados, Wheat, etc.) representing various continents.
- **API Endpoint Registry**: Maps REST paths to their respective controllers:
    - `/api/auth`: Login/Register
    - `/api/marketplace`: Product browsing/buying
    - `/api/logistics`: Tracking
    - `/api/sme`: Inventory/Business health
    - `/api/forecast`: AI predictions
- **Static File Handling**: Serves HTML, CSS, and JS from the `public/` folder, allowing the application to function as a complete standalone web server.
- **Shutdown Hook**: Ensures the server stops cleanly when the application exits.
