package org.example.service;

import org.example.dto.ChatMessageDto;

import java.util.List;

public interface ChatMessageService {
    ChatMessageDto saveMessage(String content, String username);
    List<ChatMessageDto> getTop50Messages();
    List<ChatMessageDto> getMessagesByAuthor(String username);
    List<ChatMessageDto> getAllMessages();
    List<ChatMessageDto> searchMessages(String text);
    void deleteOwnMessage(Long messageId, String username);
    void deleteAnyMessage(Long messageId);
}