package com.telecom.mobileplan.plan.dto;

import java.util.List;

public class PlanCompareRequestDto {

    private List<Long> planIds;

    public List<Long> getPlanIds() {
        return planIds;
    }

    public void setPlanIds(List<Long> planIds) {
        this.planIds = planIds;
    }
}
