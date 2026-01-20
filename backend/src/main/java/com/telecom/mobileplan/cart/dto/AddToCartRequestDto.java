package com.telecom.mobileplan.cart.dto;

public class AddToCartRequestDto {

    private Long userId;
    private Long planId;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }
}
