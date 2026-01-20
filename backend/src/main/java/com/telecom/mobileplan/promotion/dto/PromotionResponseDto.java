package com.telecom.mobileplan.promotion.dto;

public class PromotionResponseDto {

    private Long id;
    private String title;
    private String description;
    private String discount;
    private boolean isApplicable; // ✅ New Field for green border
    private boolean isExpired;    // ✅ New Field for dimming

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDiscount() { return discount; }
    public void setDiscount(String discount) { this.discount = discount; }
    
    public boolean isApplicable() { return isApplicable; }
    public void setApplicable(boolean applicable) { isApplicable = applicable; }
    
    public boolean isExpired() { return isExpired; }
    public void setExpired(boolean expired) { isExpired = expired; }
}