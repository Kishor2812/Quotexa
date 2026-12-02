package com.quotexa_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quotexa_backend.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment,Long>{

	Shipment findByQuoteId(Long quoteId);
	
	Shipment findByTrackingNumber(String trackingNumber);
}
