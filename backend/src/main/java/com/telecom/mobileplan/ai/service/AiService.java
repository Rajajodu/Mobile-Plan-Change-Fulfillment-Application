package com.telecom.mobileplan.ai.service;

import com.telecom.mobileplan.ai.dto.*;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface AiService {

    AiChatResponseDto answerGeneralQuestion(
            String question,
            Authentication authentication
    );

    List<AiPlanSuggestionDto> suggestPlans(
            String question,
            Authentication authentication
    );
}
