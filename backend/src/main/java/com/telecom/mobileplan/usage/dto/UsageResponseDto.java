package com.telecom.mobileplan.usage.dto;

import java.time.LocalDateTime;

public class UsageResponseDto {

    private double dataUsed;
    private int voiceUsed;
    private int smsUsed;
    private LocalDateTime lastResetAt;

    public double getDataUsed() { return dataUsed; }
    public void setDataUsed(double dataUsed) { this.dataUsed = dataUsed; }

    public int getVoiceUsed() { return voiceUsed; }
    public void setVoiceUsed(int voiceUsed) { this.voiceUsed = voiceUsed; }

    public int getSmsUsed() { return smsUsed; }
    public void setSmsUsed(int smsUsed) { this.smsUsed = smsUsed; }

    public LocalDateTime getLastResetAt() { return lastResetAt; }
    public void setLastResetAt(LocalDateTime lastResetAt) {
        this.lastResetAt = lastResetAt;
    }
}
