package com.quotexa_backend.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import org.springframework.stereotype.Service;

import com.quotexa_backend.dto.StlMetrics;

@Service
public class StlAnalysisService {

	public StlMetrics analyze(File file) {
		
		int triangleCount = 0;
		
		try(BufferedReader reader = new BufferedReader(new FileReader(file)))
		{
			
			String line;
			
			while((line = reader.readLine()) != null)
			{
				
				if(line.trim().startsWith("facet normal"))
				{
					triangleCount++;
				}
			}
		}
		catch(Exception e) {
			
			e.printStackTrace();
			
			StlMetrics metrics=new StlMetrics();
			
			metrics.setTriangleCount(0);
			
			metrics.setComplexityScore(1.0);
			
			return metrics;
		}
		
		
		StlMetrics metrics=new StlMetrics();
		
		metrics.setTriangleCount(triangleCount);
		
		if(triangleCount < 1000) {
			
			metrics.setComplexityScore(1.0);
		}
		
		else if(triangleCount < 5000)
		{
			metrics.setComplexityScore(1.5);
		}
		
		else if(triangleCount < 10000) {
			metrics.setComplexityScore(2.0);
		}
		
		else {
			metrics.setComplexityScore(3.0);
		}
		
		return metrics;
		
	}
}

	

















