package com.quotexa_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.quotexa_backend.entity.Manufacturer;
import com.quotexa_backend.repository.ManufacturerRepository;
@Service
public class ManufacturerMatchingService {

	@Autowired
	private ManufacturerRepository manufacturerRepository;
	
	public List<Manufacturer>getMatchingManufacturers(String process)
	{
		return manufacturerRepository.findByCapability(process);
	}
}
