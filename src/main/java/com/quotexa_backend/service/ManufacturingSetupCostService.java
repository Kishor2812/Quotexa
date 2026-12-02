package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class ManufacturingSetupCostService {

	public double getSetupCost(String process)
	{
		if(process == null || process.isBlank())
		{										
			return 500;
		}
		switch(process)
		{
		
		case "Laser Cutting":
			return 500;
			
		case "Waterjet Cutting":
			return 700;
			
		case "CNC Turning":
			return 1000;
			
		case "CNC Machining":
			return 1500;
			
		case "3D Printing":
			return 300;
			
		case "Injection Molding":
			return 2500;
			
		case "Sheet Metal":
			return 800;
			
		case "Welding":
			return 600;
			
		case "Assembly":
			return 400;
			
		default:
			return 500;
				
			
		}
	}
}
