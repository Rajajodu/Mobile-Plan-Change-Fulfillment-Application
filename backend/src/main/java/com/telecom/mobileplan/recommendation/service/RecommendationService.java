package com.telecom.mobileplan.recommendation.service;

import com.telecom.mobileplan.recommendation.dto.PlanRecommendationResponseDto;

public interface RecommendationService {

    PlanRecommendationResponseDto recommendPlan(Long userId);
}
