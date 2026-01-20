package com.telecom.mobileplan.usage.dto;

public class UpdateUsageRequestDto {

    private Long userId;
    private double dataUsed;
    private int voiceUsed;
    private int smsUsed;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public double getDataUsed() { return dataUsed; }
    public void setDataUsed(double dataUsed) { this.dataUsed = dataUsed; }

    public int getVoiceUsed() { return voiceUsed; }
    public void setVoiceUsed(int voiceUsed) { this.voiceUsed = voiceUsed; }

    public int getSmsUsed() { return smsUsed; }
    public void setSmsUsed(int smsUsed) { this.smsUsed = smsUsed; }
}
