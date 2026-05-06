# MessageController.java

## Source Code
```java
package com.agrisphere.controller;

import com.agrisphere.model.Message;
import com.agrisphere.service.MessageService;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class MessageController extends BaseController {
    private final MessageService messageService;

    @Override
    protected void handleGet(HttpExchange exchange, Map<String, String> params) throws IOException {
        if (exchange.getRequestURI().getPath().endsWith("/channel")) {
            String channel = params.get("channel");
            List<Message> messages = messageService.getChannelMessages(channel);
            sendResponse(exchange, 200, gson.toJson(messages));
        }
    }

    @Override
    protected void handlePost(HttpExchange exchange, Map<String, String> params) throws IOException {
        // [Send message logic...]
    }
}
```

## Important Parts & Notes
- **Messaging API**: expsoses the regional communication channels.
- **Auth Enforcement**: uses `getAuthUserId` to identify the sender before allowing a message to be posted.
- **Real-time Context**: Facilitates the "Africa", "Global", etc. channel communication flows requested for the platform.
- **RESTful Pattern**: Uses `GET /channel` to fetch history and `POST /channel` to send new messages.
