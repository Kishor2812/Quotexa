package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class BendDetectionService {
	
	public int detectBends(String shapeType,int faceCount) {
		
		if("Plate".equals(shapeType)) {
			
			return 0;
		}
		
		if("Bracket".equals(shapeType)) {
			
			return 1;
		}
		
		if(faceCount > 30) {
			
			return 2;
		}
		
		return 0;
	}

}
