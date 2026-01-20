package com.telecom.mobileplan.customplan.service;

import org.springframework.stereotype.Service;

import com.telecom.mobileplan.customplan.dto.CustomPlanPreviewResponseDto;
import com.telecom.mobileplan.customplan.dto.CustomPlanRequestDto;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.plan.repository.PlanRepository;

@Service
public class CustomPlanServiceImpl implements CustomPlanService {

    private final PlanRepository planRepository;

    public CustomPlanServiceImpl(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @Override
    public CustomPlanPreviewResponseDto preview(CustomPlanRequestDto request) {

        // 1️⃣ Fetch base plan from DB
        Plan basePlan = planRepository.findById(request.getBasePlanId())
                .orElseThrow(() -> new RuntimeException("Base plan not found"));

        if (!basePlan.isActive()) {
            throw new RuntimeException("Selected base plan is not active");
        }

        double basePrice = basePlan.getPrice();

        // 2️⃣ Custom additions
        double extraDataCost = request.getExtraDataGb() * 20;
        double extraSmsCost = request.getExtraSms() * 1;
        double roamingCost = request.isInternationalRoaming() ? 149 : 0;

        double finalPrice = basePrice + extraDataCost + extraSmsCost + roamingCost;

        // 3️⃣ Build response
        CustomPlanPreviewResponseDto response = new CustomPlanPreviewResponseDto();
        response.setBasePlanId(basePlan.getId());
        response.setBasePrice(basePrice);

        response.setExtraDataGb(request.getExtraDataGb());
        response.setExtraSms(request.getExtraSms());
        response.setInternationalRoaming(request.isInternationalRoaming());

        response.setExtraDataCost(extraDataCost);
        response.setExtraSmsCost(extraSmsCost);
        response.setRoamingCost(roamingCost);
        response.setFinalPrice(finalPrice);

        return response;
    }
}
