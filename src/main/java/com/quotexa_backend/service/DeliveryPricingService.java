package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class DeliveryPricingService {
	
    // ==========================
    // DELIVERY PRICE MULTIPLIER
    // ==========================

	public double getMultiplier(String deliveryType)
	{
		if(deliveryType == null || deliveryType.isBlank())
		{
			deliveryType = "Standard";
		}
		
		switch(deliveryType)
		{
		
		case "Same Day":
			return 1.80;
		
		case "Express":
			return 1.30;
			
		case "Standard":
			return 1.15;
		
		case "Economy":
			return 1.00;
		
		default:
			return 1.15;
			
	
		}
	}
	
    // ==========================
    // DELIVERY DAYS
    // ==========================

	public int getDays(String deliveryType)
	{
		
		if(deliveryType == null || deliveryType.isBlank())
		{
			deliveryType = "Standard";
		}
		
		switch(deliveryType)
		{
		
		case "Same Day":
			return 1;
			
		case "Express":
			return 3;
		
		case "Standard":
			return 7;
		
		case "Economy":
			return 10;
		
		default:
			return 7;
		}
	}
	


}
