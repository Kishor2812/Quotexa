package com.quotexa_backend.service;

import org.springframework.stereotype.Service;

@Service
public class ShapeRecognitionService {
	
	public String detectShape(
            double width,
            double height,
            double depth,
            int holeCount,
            int faceCount) {

        // Thin plate
        if(depth < 10 &&
                width > depth * 10) {

            return "Plate";
        }

        // Long cylindrical part
        if(height > width * 3) {

            return "Shaft";
        }

        // Complex geometry
        if(faceCount > 100) {

            return "Complex Part";
        }

        // Hole-rich bracket
        if(holeCount >= 4) {

            return "Bracket";
        }

        return "Block";
    }
}