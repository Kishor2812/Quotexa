package com.quotexa_backend.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.Quote;
import com.quotexa_backend.repository.QuoteRepository;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "http://localhost:3000")
public class QuoteAnalyticsController {
	
	@Autowired
	private QuoteRepository quoteRepository;
	
    // ==========================
    // TOTAL REVENUE
    // ==========================
	
	@GetMapping("/revenue")
	public double getTotalRevenue() {
		
		List<Quote> paidQuotes = quoteRepository.findByPaymentStatus("Paid");
		
        return paidQuotes.stream()
                         .mapToDouble(
	                          q -> q.getFinalAmount() != null
	                                ? q.getFinalAmount()
	                                : (q.getPrice() == null ? 0 : q.getPrice()))
	                                .sum();
					
	}
	
	
    // ==========================
    // PAID ORDERS
    // ==========================
	
	@GetMapping("/paid-orders")
	public long getPaidOrders() {
		
		return quoteRepository.countByPaymentStatus("Paid");
	}
	
    // ==========================
    // DASHBOARD SUMMARY
    // ==========================
	
	@GetMapping("/dashboard")
	public Map<String,Object> dashboard(){
		
		Map<String,Object> data = new HashMap<>();
		
		data.put("totalQuotes", quoteRepository.count());
		
		data.put("approvedQuotes", quoteRepository.countByStatus("Approved"));
		
		data.put("rejectedQuotes", quoteRepository.countByStatus("Rejected"));
		
		data.put("pendingQuotes", quoteRepository.countByStatus("Pending"));
		
		data.put("paidOrders", quoteRepository.countByPaymentStatus("Paid"));
		
		
        double revenue =
                quoteRepository
                        .findByPaymentStatus("Paid")
                        .stream()
                        .mapToDouble(
                                q -> q.getFinalAmount() != null
                                        ? q.getFinalAmount()
                                        : (q.getPrice() == null ? 0 : q.getPrice()))
                        .sum();
        
        data.put("revenue", revenue);
        
        return data;
	}
	
	

}

