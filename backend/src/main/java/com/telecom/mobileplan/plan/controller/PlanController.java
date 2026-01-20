package com.telecom.mobileplan.plan.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.telecom.mobileplan.plan.dto.PlanCompareRequestDto;
import com.telecom.mobileplan.plan.dto.PlanResponseDto;
import com.telecom.mobileplan.plan.service.PlanService;

@RestController
@RequestMapping("/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    // US 2.1 – Browse plans
    @GetMapping
    public List<PlanResponseDto> getAllPlans() {
        return planService.getAllActivePlans();
    }

    // US 2.1 – Browse by category
    @GetMapping("/category/{category}")
    public List<PlanResponseDto> getPlansByCategory(@PathVariable String category) {
        return planService.getPlansByCategory(category);
    }

    // US 2.4 – Plan details
    @GetMapping("/{planId}")
    public PlanResponseDto getPlanDetails(@PathVariable Long planId) {
        return planService.getPlanDetails(planId);
    }

    // US 2.3 – Compare plans
    @PostMapping("/compare")
    public List<PlanResponseDto> comparePlans(@RequestBody PlanCompareRequestDto request) {
        return planService.comparePlans(request);
    }

    // US 2.2 – Filter & sort
    @GetMapping("/search")
    public List<PlanResponseDto> filterPlans(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minValidity,
            @RequestParam(required = false) String sortBy) {

        return planService.filterAndSortPlans(
                category,
                minPrice,
                maxPrice,
                minValidity,
                sortBy
        );
    }
}
