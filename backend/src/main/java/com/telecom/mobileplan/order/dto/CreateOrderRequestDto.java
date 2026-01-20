package com.telecom.mobileplan.order.dto;

public class CreateOrderRequestDto {

    private Long userId;

    public CreateOrderRequestDto() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
