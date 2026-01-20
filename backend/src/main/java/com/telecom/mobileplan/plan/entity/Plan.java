package com.telecom.mobileplan.plan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plans")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private double price;
    private int validity;          // days
    private double dataPerDay;     // GB/day

    private int voiceLimit;        // minutes
    private int smsLimit;          // SMS count

    private String category;       // DATA / VOICE / ROAMING / COMBO

    @Column(length = 1000)
    private String description;

    private boolean active;

    // ---------- Getters & Setters ----------

    public Long getId() { return id; }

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

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
