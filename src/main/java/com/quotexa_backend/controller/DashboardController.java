package com.quotexa_backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.repository.QuoteRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
	
	@Autowired
	private QuoteRepository quoteRepository;
	
	
	@GetMapping("/status")
	public Map<String,Object> getStats(@RequestParam String email){
		
		Map<String,Object> status = new HashMap<>();
		
		System.out.println("Email received: " + quoteRepository.countByEmail(email)); // Debugging line to check the received email
		
		status.put("totalQuotes", quoteRepository.countByEmail(email));
		
		status.put("approvedQuotes", quoteRepository.countByEmailAndStatus(email, "Approved"));
		
		status.put("rejectedQuotes",quoteRepository.countByEmailAndStatus(email,"Rejected"));
		
		status.put("pendingQuotes",quoteRepository.countByEmailAndStatus(email, "Pending"));
		
		return status;
		
		
		
	}
	

}




