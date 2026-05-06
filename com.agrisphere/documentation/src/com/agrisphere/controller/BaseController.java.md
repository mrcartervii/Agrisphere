# BaseController.java

## Source Code
```java
package com.agrisphere.controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.google.gson.*;
// ... imports

public abstract class BaseController implements HttpHandler {
    protected final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDateTime.class, /* ... */)
            .create();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // [Method routing logic: GET, POST, PUT, DELETE...]
    }

    protected abstract void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException;
    // ... other abstract methods

    protected <T> T parseBody(HttpExchange exchange, Class<T> clazz) throws IOException {
        // [JSON body parsing logic...]
    }

    protected void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        // [Common headers including CORS...]
    }
}
```

## Important Parts & Notes
- **Architectural Foundation**: Implements `HttpHandler` and provides a reusable framework for all other controllers.
- **JSON Serialization**: Customizes **Gson** to handle `LocalDateTime` serialization, ensuring timestamps are consistent across the API.
- **Method Routing**: Automates the dispatch of requests to `handleGet`, `handlePost`, etc., based on the HTTP method.
- **Security/CORS**: `sendResponse` automatically sets necessary headers for cross-origin requests, including `Access-Control-Allow-Origin`.
- **Error Handling**: Wraps the execution in a try-catch to provide consistent `500` error responses.
- **Auth Simulation**: `getAuthUserId` provides a stub for identifying the current user, facilitating the demo experience.
