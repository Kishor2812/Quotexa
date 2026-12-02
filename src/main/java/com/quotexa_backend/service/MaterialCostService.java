package com.quotexa_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quotexa_backend.entity.Material;
import com.quotexa_backend.repository.MaterialRepository;

@Service
public class MaterialCostService {
	
	@Autowired
	private MaterialRepository materialRepository;

	private Material getMaterial(String materialName)
	{
		return materialRepository
				.findByMaterialName(materialName)
				.orElseThrow(()-> 
				new RuntimeException("Material not found: "+materialName));
		
	}
	
	public double getDensity(String materialName)
	{
		return getMaterial(materialName).getDensity();
	}
	
	
	public double getCostPerKg(String materialName) {
		
		return getMaterial(materialName).getCostPerKg();
	}
	
}
