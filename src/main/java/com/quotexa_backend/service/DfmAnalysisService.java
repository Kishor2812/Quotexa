package com.quotexa_backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class DfmAnalysisService {
	
	 public List<String> analyze(
	            double thickness,
	            int holeCount,
	            int bendCount,
	            int faceCount) {

	        List<String> feedback =new ArrayList<>();

	        if (thickness < 1.0) {
	            feedback.add("Thin wall may deform during manufacturing");
	        }

	        if (holeCount > 20) {
	            feedback.add("Large number of holes may increase cost");
	        }

	        if (bendCount > 5) {
	            feedback.add("Too many bends increase setup time");
	        }

	        if (faceCount > 200) {
	            feedback.add("Complex geometry detected");
	        }

	        if (feedback.isEmpty()) {
	            feedback.add("Design is suitable for manufacturing");
	        }

	        return feedback;
	    }
	}