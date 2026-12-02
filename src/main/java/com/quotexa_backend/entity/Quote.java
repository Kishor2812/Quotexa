package com.quotexa_backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "quotes")
public class Quote {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false)
	private String fileName;

	private String filePath;

	@Column(nullable = false)
	private String material;

	@Column(nullable = false)
	private String processName;

	@Column(nullable = false)
	private Integer quantity;

	@Column(nullable = false)
	private String status = "Pending";

	@Column(nullable = false)
	private String orderStatus = "Waiting";

	private Double price = 0.0;

	@Column(nullable = false)
	private String paymentStatus = "Pending";

	@Column(name = "payment_method")
	private String paymentMethod;

	private Double manufacturingFactor = 1.0;

	private Double volume;

	private Double weight;

	private Double materialCost;

	private String complexityLevel;

	private Double bendCost;

	private Double setupCost;

	private String deliveryType;

	private Double manufacturingCost;

	private Double gstAmount;

	private Double profitMargin;

	private Double finalAmount;

	private String invoiceNumber;

	private Integer deliveryDays = 7;

	private Integer quotationVersion = 1;

	private Long manufacturerId;

	private String manufacturerName;

	private LocalDateTime createdAt = LocalDateTime.now();

	private LocalDateTime updatedAt = LocalDateTime.now();

	private String surfaceFinish;

	private String toleranceLevel;

	private Boolean rushOrder = false;
	
	
	private String company;
	
	@Column(name = "address_line1",nullable=false)
	private String addressLine1;
	
	@Column(name = "address_line2")
	private String addressLine2;
	
	@Column(nullable=false)
	private String city;
	
	@Column(nullable=false)
	private String state;
	
	@Column(nullable=false)
	private String country;
	
	@Column(nullable=false)
	private String pincode;

	// ======================
	// CONSTRUCTOR
	// ======================

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public Quote() {
	}

	// ======================
	// GETTERS & SETTERS
	// ======================

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
		this.updatedAt = LocalDateTime.now();
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
		this.updatedAt = LocalDateTime.now();
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
		this.updatedAt = LocalDateTime.now();
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
		this.updatedAt = LocalDateTime.now();
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public Double getManufacturingFactor() {
		return manufacturingFactor;
	}

	public void setManufacturingFactor(Double manufacturingFactor) {
		this.manufacturingFactor = manufacturingFactor;
	}

	public Double getVolume() {
		return volume;
	}

	public void setVolume(Double volume) {
		this.volume = volume;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public Double getMaterialCost() {
		return materialCost;
	}

	public void setMaterialCost(Double materialCost) {
		this.materialCost = materialCost;
	}

	public String getComplexityLevel() {
		return complexityLevel;
	}

	public void setComplexityLevel(String complexityLevel) {
		this.complexityLevel = complexityLevel;
	}

	public Double getBendCost() {
		return bendCost;
	}

	public void setBendCost(Double bendCost) {
		this.bendCost = bendCost;
	}

	public Double getSetupCost() {
		return setupCost;
	}

	public void setSetupCost(Double setupCost) {
		this.setupCost = setupCost;
	}

	public String getDeliveryType() {
		return deliveryType;
	}

	public void setDeliveryType(String deliveryType) {
		this.deliveryType = deliveryType;
	}

	public Double getManufacturingCost() {
		return manufacturingCost;
	}

	public void setManufacturingCost(Double manufacturingCost) {
		this.manufacturingCost = manufacturingCost;
	}

	public Double getGstAmount() {
		return gstAmount;
	}

	public void setGstAmount(Double gstAmount) {
		this.gstAmount = gstAmount;
	}

	public Double getProfitMargin() {
		return profitMargin;
	}

	public void setProfitMargin(Double profitMargin) {
		this.profitMargin = profitMargin;
	}

	public Double getFinalAmount() {
		return finalAmount;
	}

	public void setFinalAmount(Double finalAmount) {
		this.finalAmount = finalAmount;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public Integer getDeliveryDays() {
		return deliveryDays;
	}

	public void setDeliveryDays(Integer deliveryDays) {
		this.deliveryDays = deliveryDays;
	}

	public Integer getQuotationVersion() {
		return quotationVersion;
	}

	public void setQuotationVersion(Integer quotationVersion) {
		this.quotationVersion = quotationVersion;
	}

	public Long getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(Long manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getSurfaceFinish() {
		return surfaceFinish;
	}

	public void setSurfaceFinish(String surfaceFinish) {
		this.surfaceFinish = surfaceFinish;
	}

	public String getToleranceLevel() {
		return toleranceLevel;
	}

	public void setToleranceLevel(String toleranceLevel) {
		this.toleranceLevel = toleranceLevel;
	}

	public Boolean getRushOrder() {
		return rushOrder;
	}

	public void setRushOrder(Boolean rushOrder) {
		this.rushOrder = rushOrder;
	}

	// ======================
	// JPA CALLBACK METHODS
	// ======================

	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	public void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}