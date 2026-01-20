package com.telecom.mobileplan.recommendation.controller;

import org.springframework.web.bind.annotation.*;

import com.telecom.mobileplan.recommendation.dto.PlanRecommendationResponseDto;
import com.telecom.mobileplan.recommendation.service.RecommendationService;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationService service;

    public RecommendationController(RecommendationService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public PlanRecommendationResponseDto getRecommendation(
            @PathVariable Long userId) {

        return service.recommendPlan(userId);
    }
}
