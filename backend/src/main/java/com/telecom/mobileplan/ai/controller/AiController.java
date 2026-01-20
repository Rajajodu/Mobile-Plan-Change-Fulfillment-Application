package com.telecom.mobileplan.ai.controller;

import com.telecom.mobileplan.ai.dto.*;
import com.telecom.mobileplan.ai.service.AiService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public AiChatResponseDto chat(
            @RequestBody AiChatRequestDto request,
            Authentication authentication) {

        return aiService.answerGeneralQuestion(
                request.getQuestion(), authentication);
    }

    @PostMapping("/suggest")
    public List<AiPlanSuggestionDto> suggestPlans(
            @RequestBody AiChatRequestDto request,
            Authentication authentication) {

        return aiService.suggestPlans(
                request.getQuestion(), authentication);
    }
}

