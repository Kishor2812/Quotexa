package com.quotexa_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quotexa_backend.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification,Long> {

	List<Notification> findByEmail(String email);
	
	List<Notification> findByEmailOrderByCreatedAtDesc(String email);
	
	long countByEmailAndIsReadFalse(String email);
}
