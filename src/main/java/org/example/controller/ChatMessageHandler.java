package org.example.controller;

import lombok.AllArgsConstructor;
import org.example.dto.ChatMessageDto;
import org.example.service.ChatMessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@AllArgsConstructor
public class ChatMessageHandler {

    private final ChatMessageService chatMessageService;

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessageDto broadcastMessage(@Payload ChatMessageDto incomingMessage, Principal principal) {
        return chatMessageService.saveMessage(incomingMessage.getContent(), principal.getName());
    }
}
