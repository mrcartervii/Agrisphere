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

    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }
    
    public Long getReceiverId() { return receiverId; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
}
