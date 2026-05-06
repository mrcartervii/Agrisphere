# MessageRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.model.Message;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class MessageRepository {
    private final Map<Long, Message> messages = new ConcurrentHashMap<>();

    public Message save(Message message) {
        messages.put(message.getId(), message);
        return message;
    }

    public List<Message> findByChannel(String channel) {
        return messages.values().stream()
                .filter(m -> channel.equals(m.getChannel()))
                .sorted(Comparator.comparing(Message::getTimestamp))
                .collect(Collectors.toList());
    }

    // [Other retrieval methods...]
}
```

## Important Parts & Notes
- **Channel Sorting**: `findByChannel()` automatically sorts messages by timestamp, ensuring they appear in the correct chronological order in the chat UI.
- **Direct Messaging**: `findByReceiverId()` supports private 1-on-1 communication between traders.
- **Regional Support**: Filtering by `channel` (e.g., "Africa") supports the platform's multi-continent messaging structure.
