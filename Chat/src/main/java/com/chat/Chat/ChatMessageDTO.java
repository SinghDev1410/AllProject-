package com.chat.Chat;

import lombok.Data;

@Data
public class ChatMessageDTO {
    private String roomId; // "user1_user2" or groupId
    private String sender;
    private String content;
    private boolean isGroupMessage;
}