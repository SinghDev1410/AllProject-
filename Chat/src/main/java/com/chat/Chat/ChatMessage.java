package com.chat.Chat;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessage {
    @Id
    private String id;

    private String roomId; // user1_user2 or groupId
    private String sender;
    private String content;
    private Instant timestamp;
    private MessageStatus status;
    private boolean isGroupMessage; // true for group chat
}