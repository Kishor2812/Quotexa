package com.quotexa_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.Shipment;
import com.quotexa_backend.repository.ShipmentRepository;

@RestController
@RequestMapping("/api/shipment")
@CrossOrigin(origins = "http://localhost:3000")
public class ShipmentController {
	
    @Autowired
    private ShipmentRepository shipmentRepository;

    @PostMapping
    public Shipment createShipment(@RequestBody Shipment shipment) {

        return shipmentRepository.save(shipment);
    }

    @GetMapping("/{quoteId}")
    public Shipment getShipment(@PathVariable Long quoteId) {

        return shipmentRepository.findByQuoteId(quoteId);
    }
    
    @GetMapping("/tracking/{trackingNumber}")
    public Shipment getByTrackingNumber(@PathVariable String trackingNumber) {

        return shipmentRepository.findByTrackingNumber(trackingNumber);
	}
	

}
