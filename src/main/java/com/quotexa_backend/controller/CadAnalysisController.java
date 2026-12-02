package com.quotexa_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.CadAnalysis;
import com.quotexa_backend.repository.CadAnalysisRepository;

@RestController
@RequestMapping("/api/cad")
public class CadAnalysisController {
	
	@Autowired
	private CadAnalysisRepository cadAnalysisRepository;
	
	@GetMapping("/{id}")
	public CadAnalysis getAnalysis(@PathVariable Long id) {
		
		return cadAnalysisRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("CAD Analysis Not Found"));
		
	}
	
	@GetMapping("/file/{fileName}")
	public CadAnalysis getByFileName(@PathVariable String fileName) {
		
		return cadAnalysisRepository.findByFileName(fileName)
				.orElseThrow(()->new RuntimeException("Cad Analysis Not Found: "+ fileName));
		
	}
	
	
	
	
	
	
	

}
