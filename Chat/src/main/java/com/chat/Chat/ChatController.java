package com.chat.Chat;

import com.example.chat.dto.ChatMessageDTO;
import com.example.chat.model.ChatMessage;
import com.example.chat.model.MessageStatus;
import com.example.chat.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.Instant;
import java.util.Collections;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate template;
    private final MessageRepository repo;

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessageDTO dto) {
        ChatMessage msg = ChatMessage.builder()
                .roomId(dto.getRoomId())
                .sender(dto.getSender())
                .content(dto.getContent())
                .timestamp(Instant.now())
                .status(MessageStatus.SENT)
                .isGroupMessage(dto.isGroupMessage())
                .build();
        repo.save(msg);
        template.convertAndSend("/topic/" + dto.getRoomId(), msg);
    }

    @GetMapping("/api/messages/{roomId}")
    public List<ChatMessage> getMessages(@PathVariable String roomId,
                                         @RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "50") int size) {
        PageRequest pr = PageRequest.of(page, size, Sort.by("timestamp").descending());
        Page<ChatMessage> pg = repo.findByRoomIdOrderByTimestampDesc(roomId, pr);
        List<ChatMessage> list = pg.getContent();
        Collections.reverse(list); // ascending order
        return list;
    }
}