package com.agrisphere.service;

import com.agrisphere.model.Message;
import com.agrisphere.model.User;
import com.agrisphere.repository.MessageRepository;
import com.agrisphere.repository.UserRepository;

import java.util.List;

public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    public Message sendChannelMessage(Long senderId, String channel, String content) {
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        
        Message message = new Message();
        message.setSenderId(senderId);
        message.setSenderName(sender.getFirstName() + " " + sender.getLastName());
        message.setChannel(channel);
        message.setContent(content);
        return messageRepository.save(message);
    }

    public List<Message> getChannelMessages(String channel) {
        return messageRepository.findByChannel(channel);
    }
}
