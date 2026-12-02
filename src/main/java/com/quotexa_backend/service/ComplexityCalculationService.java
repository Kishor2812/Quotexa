package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class ComplexityCalculationService {
	
	public double calculateComplexity(
            int faceCount,
            int edgeCount,
            int holeCount,
            double surfaceArea) {

        double complexity = 1.0;

        complexity += faceCount * 0.01;

        complexity += edgeCount * 0.005;

        complexity += holeCount * 0.10;

        complexity += surfaceArea * 0.00001;

        return Math.round(complexity * 100.0) / 100.0;
    
		
	}

}
