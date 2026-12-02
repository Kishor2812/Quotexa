package com.quotexa_backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "shipments")
public class Shipment {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private Long quoteId;

    private String trackingNumber;

    private String courierName;

    private String shipmentStatus;

    
	public Shipment() {
		super();
	}


	public Shipment(Long id, Long quoteId, String trackingNumber, String courierName, String shipmentStatus) {
		super();
		this.id = id;
		this.quoteId = quoteId;
		this.trackingNumber = trackingNumber;
		this.courierName = courierName;
		this.shipmentStatus = shipmentStatus;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Long getQuoteId() {
		return quoteId;
	}


	public void setQuoteId(Long quoteId) {
		this.quoteId = quoteId;
	}


	public String getTrackingNumber() {
		return trackingNumber;
	}


	public void setTrackingNumber(String trackingNumber) {
		this.trackingNumber = trackingNumber;
	}


	public String getCourierName() {
		return courierName;
	}


	public void setCourierName(String courierName) {
		this.courierName = courierName;
	}


	public String getShipmentStatus() {
		return shipmentStatus;
	}


	public void setShipmentStatus(String shipmentStatus) {
		this.shipmentStatus = shipmentStatus;
	}
	
	
	
    
    
	
	


	

}
