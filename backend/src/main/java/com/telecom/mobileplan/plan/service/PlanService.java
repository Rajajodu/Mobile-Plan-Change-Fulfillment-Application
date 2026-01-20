package com.telecom.mobileplan.plan.service;

import java.util.List;

import com.telecom.mobileplan.plan.dto.ChangePlanRequestDto;
import com.telecom.mobileplan.plan.dto.PlanCompareRequestDto;
import com.telecom.mobileplan.plan.dto.PlanResponseDto;

public interface PlanService {

    // EPIC-2
    List<PlanResponseDto> getAllActivePlans();

    List<PlanResponseDto> getPlansByCategory(String category);

    PlanResponseDto getPlanDetails(Long planId);

    List<PlanResponseDto> comparePlans(PlanCompareRequestDto request);

    List<PlanResponseDto> filterAndSortPlans(
            String category,
            Double minPrice,
            Double maxPrice,
            Integer minValidity,
            String sortBy
    );

    // Existing
    void changePlan(ChangePlanRequestDto request);
}
