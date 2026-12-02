package com.quotexa_backend.dto;

public class QuotePreviewResponse {
	
	private Double materialCost;
	private Double manufacturingCost;
	private Double profitMargin;
	private Double gstAmount;
	private Double finalAmount;
	public Double getMaterialCost() {
		return materialCost;
	}
	public void setMaterialCost(Double materialCost) {
		this.materialCost = materialCost;
	}
	public Double getManufacturingCost() {
		return manufacturingCost;
	}
	public void setManufacturingCost(Double manufacturingCost) {
		this.manufacturingCost = manufacturingCost;
	}
	public Double getProfitMargin() {
		return profitMargin;
	}
	public void setProfitMargin(Double profitMargin) {
		this.profitMargin = profitMargin;
	}
	public Double getGstAmount() {
		return gstAmount;
	}
	public void setGstAmount(Double gstAmount) {
		this.gstAmount = gstAmount;
	}
	public Double getFinalAmount() {
		return finalAmount;
	}
	public void setFinalAmount(Double finalAmount) {
		this.finalAmount = finalAmount;
	}
	
	

}
