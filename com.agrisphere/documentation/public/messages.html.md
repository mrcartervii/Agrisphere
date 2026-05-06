# messages.html

## Source Code
```html
<div class="chat-layout">
    <div class="chat-sidebar">
        <div class="channel-header">Regional Channels</div>
        <ul class="channel-list" id="channelList">
            <!-- [Africa, Europe, Asia, etc. channel items] -->
        </ul>
    </div>
    <div class="chat-main">
        <div class="chat-header" id="chatHeader">Africa Farmers Hub</div>
        <div class="chat-messages" id="chatMessages">
            <!-- Messages load here -->
        </div>
        <form class="chat-input-area" id="chatForm">
            <input type="text" id="messageInput" placeholder="...">
            <button type="submit">Send</button>
        </form>
    </div>
</div>
```

## Important Parts & Notes
- **Regional Hubs**: Implements a Slack-like interface for continent-specific community discussions.
- **Real-time Feel**: Uses a 5-second polling mechanism (`setInterval`) to fetch new messages automatically.
- **Context-Aware**: Automatically identifies "own" messages to apply reversed styling (blue bubbles on the right).
- **Auto-scroll**: Ensures the chat always stays focused on the latest conversation by scrolling to the bottom after every load or send.
