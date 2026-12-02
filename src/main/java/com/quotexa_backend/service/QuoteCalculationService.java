package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class QuoteCalculationService {
	
    // ==========================
    // MATERIAL DENSITY
    // ==========================

	public double getMaterialDensity(String material)
	{
		
		switch(material)
		{
		
		case "Aluminum":
			return 2.70;
			
		case "Steel":
		case "Stainless Steel":
			return 7.85;
			
		case "Titanium":
			return 4.50;
		
		case "Copper":
			return 8.96;
			
		case "ABS Plastic":
			return 1.04;
			
		case "Nylon":
			return 1.15;
			
		default:
			return 1.00;
			
		}
	}
	
    // ==========================
    // COMPLEXITY LEVEL
    // ==========================

	public String getComplexityLevel(double score)
	{
		if(score <= 1.5)
		{
			return "Simple";
		}
		
		if(score <= 3.0)
		{
			return "Medium";
		}
		
		if(score <= 5.0)
		{
			return "Complex";
		}
		
		return "Very Complex";
	}

}
