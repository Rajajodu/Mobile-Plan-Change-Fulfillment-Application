package com.telecom.mobileplan.customplan.dto;

public class CustomPlanPreviewResponseDto {
	 private Long basePlanId;
	    private double basePrice;

	    private int extraDataGb;
	    private int extraSms;
	    private boolean internationalRoaming;

	    private double extraDataCost;
	    private double extraSmsCost;
	    private double roamingCost;

	    private double finalPrice;

	    // Getters & Setters

	    public Long getBasePlanId() {
	        return basePlanId;
	    }

	    public void setBasePlanId(Long basePlanId) {
	        this.basePlanId = basePlanId;
	    }

	    public double getBasePrice() {
	        return basePrice;
	    }

	    public void setBasePrice(double basePrice) {
	        this.basePrice = basePrice;
	    }

	    public int getExtraDataGb() {
	        return extraDataGb;
	    }

	    public void setExtraDataGb(int extraDataGb) {
	        this.extraDataGb = extraDataGb;
	    }

	    public int getExtraSms() {
	        return extraSms;
	    }

	    public void setExtraSms(int extraSms) {
	        this.extraSms = extraSms;
	    }

	    public boolean isInternationalRoaming() {
	        return internationalRoaming;
	    }

	    public void setInternationalRoaming(boolean internationalRoaming) {
	        this.internationalRoaming = internationalRoaming;
	    }

	    public double getExtraDataCost() {
	        return extraDataCost;
	    }

	    public void setExtraDataCost(double extraDataCost) {
	        this.extraDataCost = extraDataCost;
	    }

	    public double getExtraSmsCost() {
	        return extraSmsCost;
	    }

	    public void setExtraSmsCost(double extraSmsCost) {
	        this.extraSmsCost = extraSmsCost;
	    }

	    public double getRoamingCost() {
	        return roamingCost;
	    }

	    public void setRoamingCost(double roamingCost) {
	        this.roamingCost = roamingCost;
	    }

	    public double getFinalPrice() {
	        return finalPrice;
	    }

	    public void setFinalPrice(double finalPrice) {
	        this.finalPrice = finalPrice;
	    }

}
