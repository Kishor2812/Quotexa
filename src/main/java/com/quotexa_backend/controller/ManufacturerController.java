package com.quotexa_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.Manufacturer;
import com.quotexa_backend.repository.ManufacturerRepository;

@RestController
@RequestMapping("/api/manufacturers")
@CrossOrigin(origins="http://localhost:3000")
public class ManufacturerController {
	
	@Autowired
	private ManufacturerRepository manufacturerRepository;
	
	
	@PostMapping
	public Manufacturer saveManufacturer(@RequestBody Manufacturer manufacturer) {
		
		return manufacturerRepository.save(manufacturer);
	}
	
	
	@GetMapping
	public List<Manufacturer> getAllManufacturers(){
		
		return manufacturerRepository.findAll();
	}
	
	@DeleteMapping("/{id}")
	public void deleteManufacturer(@PathVariable Long id) {
		
		manufacturerRepository.deleteById(id);
	}
	
	
	
	
	
	
	
	
	
	
	

}
