package com.telecom.mobileplan.plan.dto;

public class PlanResponseDto {

    private Long id;
    private String planName;
    private double price;
    private int validity;
    private double dataPerDay;
    private int voiceLimit;
    private int smsLimit;
    private String category;
    private String description;

    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getValidity() { return validity; }
    public void setValidity(int validity) { this.validity = validity; }

    public double getDataPerDay() { return dataPerDay; }
    public void setDataPerDay(double dataPerDay) { this.dataPerDay = dataPerDay; }

    public int getVoiceLimit() { return voiceLimit; }
    public void setVoiceLimit(int voiceLimit) { this.voiceLimit = voiceLimit; }

    public int getSmsLimit() { return smsLimit; }
    public void setSmsLimit(int smsLimit) { this.smsLimit = smsLimit; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
