package org.example.controller;

import lombok.AllArgsConstructor;
import org.example.dto.ChatMessageDto;
import org.example.service.ChatMessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@AllArgsConstructor
public class ChatController {

    private final ChatMessageService messageService;

    @GetMapping("/chat")
    public String getChat(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("messages", messageService.getTop50Messages());
        return "chat";
    }

    @GetMapping("/chat/public")
    public String getPublicChat(Model model) {
        model.addAttribute("messages", messageService.getTop50Messages());
        return "public_chat";
    }

    @GetMapping("/chat/my")
    public String getMyMessages(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        model.addAttribute("messages", messageService.getMessagesByAuthor(userDetails.getUsername()));
        return "my_messages";
    }

    @PostMapping("/chat/{id}/delete")
    public String deleteMessage(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        try {
            messageService.deleteOwnMessage(id, userDetails.getUsername());
        } catch (Exception e) {
            return "redirect:/chat?error=Forbidden";
        }
        return "redirect:/chat/my";
    }
}