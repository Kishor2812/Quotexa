package com.quotexa_backend.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.UserAddress;
import com.quotexa_backend.service.UserAddressService;

@RestController
@RequestMapping("/api/address")
@CrossOrigin(origins = "*")
public class UserAddressController {
	
	
	@Autowired
	private  UserAddressService  userAddressService;
	
	// Check if address exists
	
	@GetMapping("/check")
	public ResponseEntity<Boolean> checkAddress(@RequestParam String email){
		
		boolean exists = userAddressService.addressExists(email);
		
		return ResponseEntity.ok(exists);
	}
	
	
	//Save Address 
	
	@PostMapping
	public ResponseEntity<?> saveAddress(@RequestBody UserAddress address){
		
		UserAddress savedAddress = userAddressService.saveAddress(address);
		
		return ResponseEntity.ok(savedAddress);
	}
	
	//Get Address By Email
	
	@GetMapping
	public ResponseEntity<?> getAddress(@RequestParam String email){
		
		Optional<UserAddress> address = userAddressService.getAddressByEmail(email);
		
		if(address.isPresent()) {
			
			return ResponseEntity.ok(address.get());
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	

}
