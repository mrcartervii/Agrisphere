package com.agrisphere.controller;

import com.agrisphere.model.Message;
import com.agrisphere.service.MessageService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class MessageController extends BaseController {
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();
        
        if (path.endsWith("/channel")) {
            String channel = params.get("channel");
            List<Message> messages = messageService.getChannelMessages(channel);
            sendResponse(exchange, 200, gson.toJson(messages));
        } else {
            sendResponse(exchange, 404, "{\"error\":\"Not found\"}");
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/channel")) {
            SendMessageRequest req = parseBody(exchange, SendMessageRequest.class);
            Long userId = getAuthUserId(exchange);
            if (userId == null) {
                sendResponse(exchange, 401, "{\"error\":\"Unauthorized\"}");
                return;
            }
            Message message = messageService.sendChannelMessage(userId, req.channel, req.content);
            sendResponse(exchange, 201, gson.toJson(message));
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

    private static class SendMessageRequest {
        String channel;
        String content;
    }
}
