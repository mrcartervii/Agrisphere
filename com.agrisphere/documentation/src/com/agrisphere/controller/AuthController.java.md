# AuthController.java

## Source Code
```java
package com.agrisphere.controller;

import com.agrisphere.model.User;
import com.agrisphere.model.UserRole;
import com.agrisphere.service.UserService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AuthController extends BaseController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/register")) {
            RegisterRequest request = parseBody(exchange, RegisterRequest.class);
            // [Mapping and registration logic...]
            sendResponse(exchange, 201, gson.toJson(response));
        } else if (path.endsWith("/login")) {
            LoginRequest request = parseBody(exchange, LoginRequest.class);
            User user = userService.authenticate(request.email, request.password);
            // [Response construction...]
            sendResponse(exchange, 200, gson.toJson(response));
        }
        // ...
    }

    // [Inner Request DTOs...]
}
```

## Important Parts & Notes
- **Security Entry Point**: Handles the registration and authentication flows via `/register` and `/login`.
- **Identity Mapping**: Converts flat `RegisterRequest` JSON into a structured `User` model before passing it to the service layer.
- **State management**: returns the `userId` and `role` upon successful login, which the frontend (in `app.js`) uses to manage UI access and session state.
- **Data Transfer Objects (DTOs)**: Uses private static inner classes (`RegisterRequest`, `LoginRequest`) to cleanly map incoming JSON payloads.
