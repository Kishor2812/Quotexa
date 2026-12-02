package com.quotexa_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quotexa_backend.entity.Quote;

public interface QuoteRepository extends JpaRepository<Quote,Long> {
	
	List<Quote> findByEmail(String email);
	
	long countByStatus(String status);
	
	long countByEmail(String email);
	
	long countByEmailAndStatus(String email,String status);
	
    List<Quote> findByStatus(String status);
    
    List<Quote> findByPaymentStatus(String paymentStatus);
    
    long countByPaymentStatus(String paymentStatus);
    
    List<Quote> findByManufacturerId(Long manufacturerId);
    
}
