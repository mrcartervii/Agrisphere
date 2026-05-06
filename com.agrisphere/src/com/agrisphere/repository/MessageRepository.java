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

    public List<Message> findByReceiverId(Long receiverId) {
        return messages.values().stream()
                .filter(m -> receiverId.equals(m.getReceiverId()))
                .sorted(Comparator.comparing(Message::getTimestamp))
                .collect(Collectors.toList());
    }
}
