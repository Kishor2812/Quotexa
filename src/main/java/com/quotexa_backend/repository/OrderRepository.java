package com.quotexa_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quotexa_backend.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{
	
	long countByOrderStatus(String orderStatus);
	
	List<Order> findByCustomerEmail(String customerEmail);
	
	List<Order> findByManufacturerName(String manufacturerName);
	
	long countByCustomerEmail(String customerEmail);
	
	long countByCustomerEmailAndOrderStatus(String customerEmail,String orderStatus);
	
	Optional<Order> findByQuoteId(Long quoteId);

}
