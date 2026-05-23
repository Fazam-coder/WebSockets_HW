package org.example.controller;

import org.example.dto.ChatMessageDto;
import org.example.service.ChatMessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminChatController {

    private final ChatMessageService messageService;

    public AdminChatController(ChatMessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/messages")
    public List<ChatMessageDto> getAllMessages() {
        return messageService.getAllMessages();
    }

    @DeleteMapping("/messages/{id}")
    public ResponseEntity<String> deleteAnyMessage(@PathVariable Long id) {
        try {
            messageService.deleteAnyMessage(id);
            return ResponseEntity.ok("Message deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
