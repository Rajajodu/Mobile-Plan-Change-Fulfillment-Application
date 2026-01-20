package com.telecom.mobileplan.customplan.dto;

public class ConfirmCustomPlanRequestDto {

    private Long userId;
    private Long basePlanId;
    private int extraDataGb;
    private int extraSms;
    private boolean internationalRoaming;
    private double finalPrice;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getBasePlanId() { return basePlanId; }
    public void setBasePlanId(Long basePlanId) { this.basePlanId = basePlanId; }

    public int getExtraDataGb() { return extraDataGb; }
    public void setExtraDataGb(int extraDataGb) { this.extraDataGb = extraDataGb; }

    public int getExtraSms() { return extraSms; }
    public void setExtraSms(int extraSms) { this.extraSms = extraSms; }

    public boolean isInternationalRoaming() { return internationalRoaming; }
    public void setInternationalRoaming(boolean internationalRoaming) {
        this.internationalRoaming = internationalRoaming;
    }

    public double getFinalPrice() { return finalPrice; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }
}
