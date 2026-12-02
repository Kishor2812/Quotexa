package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class PartClassificationService {
	
	public String classifyPart(
						        double width,
						        double height,
						        double depth,
						        int faceCount
						       ) {

	    double maxDimension =Math.max(width,Math.max(height, depth));

	    double thicknessRatio = maxDimension / depth;

	    // Sheet Metal
	    if (depth <= 15 && thicknessRatio >= 3 ) {

	        return "Sheet Metal";
	    }

	    // 3D Printing
	    if (faceCount > 200) {

	        return "3D Printed Part";
	    }

	    // CNC
	    return "Machined Part";
	}
}





