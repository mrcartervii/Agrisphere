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
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/register")) {
            RegisterRequest request = parseBody(exchange, RegisterRequest.class);
            User user = new User();
            user.setEmail(request.email);
            user.setFirstName(request.firstName);
            user.setLastName(request.lastName);
            user.setPhone(request.phone);
            user.setRole(UserRole.valueOf(request.role));
            user.setCompanyName(request.companyName);
            user.setCountry(request.country);

            User registered = userService.register(user, request.password);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("userId", registered.getId());
            response.put("message", "Registration successful. Please verify your email.");
            sendResponse(exchange, 201, gson.toJson(response));

        } else if (path.endsWith("/login")) {
            LoginRequest request = parseBody(exchange, LoginRequest.class);
            User user = userService.authenticate(request.email, request.password);
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("userId", user.getId());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().toString());
            response.put("firstName", user.getFirstName());
            response.put("lastName", user.getLastName());
            sendResponse(exchange, 200, gson.toJson(response));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePut(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    @Override
    protected void handleDelete(HttpExchange exchange, Map<String, String> params) throws IOException {
        sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
    }

    private static class RegisterRequest {
        String email;
        String password;
        String firstName;
        String lastName;
        String phone;
        String role;
        String companyName;
        String country;
    }

    private static class LoginRequest {
        String email;
        String password;
    }
}
