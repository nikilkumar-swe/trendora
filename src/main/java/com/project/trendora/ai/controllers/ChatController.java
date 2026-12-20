package com.project.trendora.ai.controllers;

import com.project.trendora.ai.dto.ChatRequest;
import com.project.trendora.ai.dto.ChatResponse;
import com.project.trendora.ai.services.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService){
        this.chatService=chatService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request){
        String response=chatService.chat(request.getMessage());

        return new ChatResponse(response);
    }

}
