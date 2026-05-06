# MessageService.java

## Source Code
```java
package com.agrisphere.service;

import com.agrisphere.model.Message;
import com.agrisphere.model.User;
import com.agrisphere.repository.MessageRepository;
import com.agrisphere.repository.UserRepository;

import java.util.List;

public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public Message sendChannelMessage(Long senderId, String channel, String content) {
        // [Message creation with sender lookup...]
    }

    public List<Message> getChannelMessages(String channel) {
        return messageRepository.findByChannel(channel);
    }
}
```

## Important Parts & Notes
- **Regional Communication**: Facilitates real-time (simulated) chat within continent-specific hubs (channels).
- **Denormalization**: Automatically fetches the sender's name from the `UserRepository` to populate the `Message` object, ensuring the UI has the required display data without extra lookups.
- **Thread Safety**: Relies on the `MessageRepository`'s thread-safe storage.
