package org.example.service.impl;

import lombok.AllArgsConstructor;
import org.example.dto.ChatMessageDto;
import org.example.dto.UserDto;
import org.example.entity.ChatMessage;
import org.example.entity.User;
import org.example.repository.ChatMessageRepository;
import org.example.service.ChatMessageService;
import org.example.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class ChatMessageServiceImpl implements ChatMessageService {

    private final ChatMessageRepository messageRepository;
    private final UserService userService;

    @Override
    public ChatMessageDto saveMessage(String content, String username) {
        User author = userService.findEntityByUsername(username);

        ChatMessage message = new ChatMessage();
        message.setContent(content);
        message.setSentAt(LocalDateTime.now());
        message.setAuthor(author);

        ChatMessage saved = messageRepository.save(message);
        return mapToDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDto> getTop50Messages() {
        return messageRepository.findTop50ByOrderBySentAtDesc().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDto> getMessagesByAuthor(String username) {
        User author = userService.findEntityByUsername(username);
        return messageRepository.findByAuthor(author).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDto> getAllMessages() {
        return messageRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatMessageDto> searchMessages(String text) {
        return messageRepository.searchByContent(text).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteOwnMessage(Long messageId, String username) {
        ChatMessage message = messageRepository.findById(messageId)
                .orElseThrow(() -> new IllegalArgumentException("Message not found"));

        if (!message.getAuthor().getUsername().equals(username)) {
            throw new IllegalArgumentException("You can only delete your own messages");
        }
        messageRepository.delete(message);
    }

    @Override
    public void deleteAnyMessage(Long messageId) {
        if (!messageRepository.existsById(messageId)) {
            throw new IllegalArgumentException("Message not found");
        }
        messageRepository.deleteById(messageId);
    }

    private ChatMessageDto mapToDto(ChatMessage message) {
        UserDto authorDto = new UserDto(
                message.getAuthor().getId(),
                message.getAuthor().getUsername(),
                message.getAuthor().getRole()
        );
        return new ChatMessageDto(
                message.getId(),
                message.getContent(),
                message.getSentAt(),
                authorDto
        );
    }
}
