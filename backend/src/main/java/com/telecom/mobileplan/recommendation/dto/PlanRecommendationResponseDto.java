package com.telecom.mobileplan.recommendation.dto;

public class PlanRecommendationResponseDto {

    private String recommendedPlan;
    private String reason;

    public String getRecommendedPlan() {
        return recommendedPlan;
    }

    public void setRecommendedPlan(String recommendedPlan) {
        this.recommendedPlan = recommendedPlan;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
