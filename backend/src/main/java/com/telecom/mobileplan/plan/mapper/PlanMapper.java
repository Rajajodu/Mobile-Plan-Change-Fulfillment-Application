package com.telecom.mobileplan.plan.mapper;

import com.telecom.mobileplan.plan.dto.PlanResponseDto;
import com.telecom.mobileplan.plan.entity.Plan;

public class PlanMapper {

    public static PlanResponseDto toDto(Plan plan) {

        PlanResponseDto dto = new PlanResponseDto();
        dto.setId(plan.getId());
        dto.setPlanName(plan.getPlanName());
        dto.setPrice(plan.getPrice());
        dto.setValidity(plan.getValidity());
        dto.setDataPerDay(plan.getDataPerDay());
        dto.setVoiceLimit(plan.getVoiceLimit());
        dto.setSmsLimit(plan.getSmsLimit());
        dto.setCategory(plan.getCategory());
        dto.setDescription(plan.getDescription());

        return dto;
    }
}
