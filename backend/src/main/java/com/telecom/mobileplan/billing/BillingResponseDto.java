package com.telecom.mobileplan.billing;

public class BillingResponseDto {
	private String planName;
    private double baseAmount;

    private double dataUsed;
    private int voiceUsed;
    private int smsUsed;

    private double totalPayable;

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public double getBaseAmount() { return baseAmount; }
    public void setBaseAmount(double baseAmount) { this.baseAmount = baseAmount; }

    public double getDataUsed() { return dataUsed; }
    public void setDataUsed(double dataUsed) { this.dataUsed = dataUsed; }

    public int getVoiceUsed() { return voiceUsed; }
    public void setVoiceUsed(int voiceUsed) { this.voiceUsed = voiceUsed; }

    public int getSmsUsed() { return smsUsed; }
    public void setSmsUsed(int smsUsed) { this.smsUsed = smsUsed; }

    public double getTotalPayable() { return totalPayable; }
    public void setTotalPayable(double totalPayable) {
        this.totalPayable = totalPayable;
    }

}
