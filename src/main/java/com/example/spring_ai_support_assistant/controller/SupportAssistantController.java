package com.example.spring_ai_support_assistant.controller;

import com.example.spring_ai_support_assistant.dto.AskRequest;
import com.example.spring_ai_support_assistant.dto.AskResponse;
import com.example.spring_ai_support_assistant.service.SupportAssistantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistant")
public class SupportAssistantController {

    private final SupportAssistantService supportAssistantService;

    public SupportAssistantController(SupportAssistantService supportAssistantService) {
        this.supportAssistantService = supportAssistantService;
    }

    @PostMapping("/ask")
    public AskResponse ask(@RequestBody AskRequest request) {
        String answer = supportAssistantService.ask(request.getQuestion());
        return new AskResponse(answer);
    }
}