package com.quotexa_backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quotexa_backend.entity.UserAddress;
import com.quotexa_backend.repository.UserAddressRepository;

@Service
public class UserAddressService {
	
	@Autowired
	private UserAddressRepository userAddressRepository;
	
	
	public UserAddress saveAddress(UserAddress address) {
		
		Optional<UserAddress> existing = userAddressRepository
				.findByEmail(address.getEmail());
		
		if(existing.isPresent()) {
			
			UserAddress saved = existing.get();
			
			saved.setCompany(address.getCompany());
			
			saved.setAddressLine1(address.getAddressLine1());
			
			saved.setAddressLine2(address.getAddressLine2());
			
			saved.setCity(address.getCity());
			
			saved.setState(address.getState());
			
			saved.setCountry(address.getCountry());
			
			saved.setPincode(address.getPincode());
			
			
			return userAddressRepository.save(saved);
		}
		
		return userAddressRepository.save(address);
		
	}
	
	//Check address exists
	
	public boolean addressExists(String email) {
		
		return userAddressRepository.existsByEmail(email);
	}
	
	//Get Address By Email
	
	public Optional<UserAddress> getAddressByEmail(String email){
		
		return userAddressRepository.findByEmail(email);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}








