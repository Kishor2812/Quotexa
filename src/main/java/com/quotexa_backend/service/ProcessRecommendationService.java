package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class ProcessRecommendationService {
	
	public String recommendProcess(String partCategory)
	{
		
		if("Sheet Metal".equals(partCategory))
		{
			return "Laser Cutting";
		}
		
		if("3D Printed Part".equals(partCategory))
		{
			return "3D Printing";
		}
		
		return "CNC Machining";
	}

}
