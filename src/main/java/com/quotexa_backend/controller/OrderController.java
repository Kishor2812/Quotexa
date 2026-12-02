package com.quotexa_backend.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.Order;
import com.quotexa_backend.entity.Quote;
import com.quotexa_backend.repository.OrderRepository;
import com.quotexa_backend.repository.QuoteRepository;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private QuoteRepository quoteRepository;
	
	
    // ==========================
    // APPROVE QUOTE
    // ==========================
	
	
	@PostMapping("/approve/{quoteId}")
	public Order approveQuote(@PathVariable Long quoteId) {
		
		Quote quote = quoteRepository.findById(quoteId).orElseThrow();
		
		
		Order order = new Order();
		
		order.setQuoteId(quote.getId());
		
		order.setCustomerEmail(quote.getEmail());
		
		order.setManufacturerName(quote.getManufacturerName());
		
		order.setOrderStatus("Created");
		
		return orderRepository.save(order);
	}
	
	
    // ==========================
    // ASSIGN ORDER
    // ==========================
	
	@PutMapping("/assign/{id}")
	public Order assignOrder(@PathVariable Long id) {
		
		Order order = orderRepository.findById(id).orElseThrow();
		
		order.setOrderStatus("Assigned");
		
		order.setAssignedAt(LocalDateTime.now());
		
		return orderRepository.save(order);
	}
	
	
	
    // ==========================
    // START MANUFACTURING
    // ==========================
	
	@PutMapping("/manufacturing/{id}")
	public Order startManufacturing(@PathVariable Long id) {
		
		Order order = orderRepository.findById(id).orElseThrow();
		
		order.setOrderStatus("Manufacturing");
		
		order.setManufacturingStartedAt(LocalDateTime.now());
		
		return orderRepository.save(order);
		
	}
	
    // ==========================
    // QUALITY CHECK
    // ==========================
	
	@PutMapping("/qc/{id}")
	public Order qualityCheck(@PathVariable Long id) {
		
		Order order = orderRepository.findById(id).orElseThrow();
		
		order.setOrderStatus("Quality Check");
		
		order.setQcCompletedAt(LocalDateTime.now());
		
		return orderRepository.save(order);
	}
	
    // ==========================
    // SHIP ORDER
    // ==========================
	
	@PutMapping("/ship/{id}")
	public Order shipOrder(@PathVariable Long id) {
		
		Order order = orderRepository.findById(id).orElseThrow();
		
		
		order.setOrderStatus("Shipped");
		
		order.setShippedAt(LocalDateTime.now());
		
		order.setTrackingNumber("TRK" +System.currentTimeMillis());
		
		order.setCourierName("BlueDart");
		
		order.setEstimatedDeliveryDate(LocalDate.now().plusDays(5));
		
		return orderRepository.save(order);
		
		
	}
	
    // ==========================
    // SHIP ORDER
    // ==========================
	
	@PutMapping("/deliver/{id}")
	public Order deliverOrder(@PathVariable Long id) {
		
		Order order = orderRepository.findById(id).orElseThrow();
		
		order.setOrderStatus("Delivered");
		
		order.setDeliveredAt(LocalDateTime.now());
		
		return orderRepository.save(order);
	}
	
	 // ==========================
	 // MARK PAYMENT AS PAID
	 // ==========================
	
	@PutMapping("/payment/{quoteId}")
	public Quote markPaymentAsPaid(@PathVariable Long quoteId) {
		
		Quote quote = quoteRepository.findById(quoteId).orElseThrow();
		
		quote.setPaymentStatus("Paid");
		
		return quoteRepository.save(quote);
	}
	
	
    // ==========================
    // GET ORDER
    // ==========================
	
	@GetMapping("/{id}")
	public Order getOrder(@PathVariable Long id) {
		
		return orderRepository.findById(id).orElseThrow();
	}
	
    // ==========================
    // TRACK ORDER
    // ==========================
	
	@GetMapping("/tracking/{quoteId}")
	public Order trackOrder(@PathVariable Long quoteId) {
		
		return orderRepository.findById(quoteId).orElseThrow(()->new RuntimeException("Order Not Found"));
	}
	

}
