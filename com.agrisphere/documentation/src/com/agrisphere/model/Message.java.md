# Message.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;

public class Message extends BaseEntity {
    private Long senderId;
    private Long receiverId; // null if channel message
    private String channel; // e.g., "Africa", "Europe", "Asia", "North America", "South America"
    private String content;
    private LocalDateTime timestamp;
    private boolean isRead;
    private String senderName; // Denormalized for convenience

    public Message() {
        super();
        this.timestamp = LocalDateTime.now();
        this.isRead = false;
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Regional Channels**: The `channel` field allows the platform to organize real-time messages by continent (e.g., an "Africa" hub).
- **Flexibility**: Works for both direct peer-to-peer (via `receiverId`) and broadcast channel messages.
- **Convenience**: `senderName` is stored on the message object to avoid frequent database joins during chat display.
