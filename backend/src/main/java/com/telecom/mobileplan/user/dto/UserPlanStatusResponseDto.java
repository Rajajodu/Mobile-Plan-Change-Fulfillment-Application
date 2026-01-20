package com.telecom.mobileplan.user.dto;

import java.time.LocalDate;

public class UserPlanStatusResponseDto {

    private String planName;

    private LocalDate activationDate;
    private LocalDate expiryDate;
    private long remainingDays;

    private double dataUsed;
    private double dataRemaining;

    private int smsUsed;
    private int smsRemaining;

    private int voiceUsed;
    private int voiceRemaining;
    
    private boolean hasActivePlan;
    private String message;

    // getters & setters

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public LocalDate getActivationDate() { return activationDate; }
    public void setActivationDate(LocalDate activationDate) {
        this.activationDate = activationDate;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public long getRemainingDays() { return remainingDays; }
    public void setRemainingDays(long remainingDays) {
        this.remainingDays = remainingDays;
    }

    public double getDataUsed() { return dataUsed; }
    public void setDataUsed(double dataUsed) { this.dataUsed = dataUsed; }

    public double getDataRemaining() { return dataRemaining; }
    public void setDataRemaining(double dataRemaining) {
        this.dataRemaining = dataRemaining;
    }

    public int getSmsUsed() { return smsUsed; }
    public void setSmsUsed(int smsUsed) { this.smsUsed = smsUsed; }

    public int getSmsRemaining() { return smsRemaining; }
    public void setSmsRemaining(int smsRemaining) {
        this.smsRemaining = smsRemaining;
    }

    public int getVoiceUsed() { return voiceUsed; }
    public void setVoiceUsed(int voiceUsed) { this.voiceUsed = voiceUsed; }

    public int getVoiceRemaining() { return voiceRemaining; }
    public void setVoiceRemaining(int voiceRemaining) {
        this.voiceRemaining = voiceRemaining;
    }
	public boolean isHasActivePlan() {
		return hasActivePlan;
	}
	public void setHasActivePlan(boolean hasActivePlan) {
		this.hasActivePlan = hasActivePlan;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
    
}
