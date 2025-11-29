package com.tutorbot.pdf.controller;

import com.tutorbot.pdf.service.ChatService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping
    public Mono<String> chat(@RequestParam String message) {
        String response = chatService.chat(message);
        return Mono.just(response);
    }
}
