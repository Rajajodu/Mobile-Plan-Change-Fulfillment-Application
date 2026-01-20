package com.telecom.mobileplan.activation.dto;

public class ActivationResponseDto {

    private String message;
    private Long userId;
    private Long planId;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
}
