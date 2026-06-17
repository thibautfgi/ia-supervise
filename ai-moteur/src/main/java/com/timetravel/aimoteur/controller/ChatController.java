package com.timetravel.aimoteur.controller;

import com.timetravel.aimoteur.dto.ChatDtos.ChatRequest;
import com.timetravel.aimoteur.dto.ChatDtos.ChatResponse;
import com.timetravel.aimoteur.service.MistralService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint du chatbot IA. Delegue a Mistral, avec fallback automatique. */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final MistralService mistralService;

    public ChatController(MistralService mistralService) {
        this.mistralService = mistralService;
    }

    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String reply = mistralService.chat(request.messages());
        if (reply == null || reply.isBlank()) {
            return new ChatResponse(mistralService.fallbackReply(request.messages()), true);
        }
        return new ChatResponse(reply, false);
    }
}
