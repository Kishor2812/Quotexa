package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class ManufacturingCostService {
	
	public double calculateCost(
			
			double volume,
			double surfaceArea,
			int holeCount,
			String process,
			int quantity
			) {
		
		//Machine Cost based on volume
		
		double machiningCost = volume * 0.003;
		
		//Surface finishing cost
		
		double finishingCost = surfaceArea * 0.008;
		
		//Hole machining cost
		
		double holeCost = holeCount * 12;
		
		//Process cost
		
		double processCost=0;
		
		switch(process) {
		
		case "Laser Cutting":
			processCost = 120;
			break;
			
		case "CNC Machining":
			processCost = 350;
			break;
			
		case "3D Printing":
			processCost = 220;
			break;
			
		case "Injection Molding":
			processCost = 500;
			break;
			
		case "Sheet Metal":
			processCost = 280;
			break;
			
		default:
			processCost = 150;
		}
		
		//Quantity Multiplier
		
		double quantityFactor;
		
		if(quantity >= 100)
		{
			quantityFactor = 0.75;
		}
		else if(quantity >= 50)
		{
			quantityFactor = 0.85;
		}
		else if(quantity >= 10)
		{
			quantityFactor = 0.95;
		}
		else
		{
			quantityFactor = 1.0;
		}
		
		
		double manufacturingCost = machiningCost
				                   + finishingCost
				                   + holeCost
				                   +processCost;
				                   
		
		manufacturingCost = manufacturingCost *  quantity *quantityFactor;
		
		return Math.round(manufacturingCost * 100.0) / 100.0;
		
				                   
		
		
		
		
		
		
		
		
		
	}

}
