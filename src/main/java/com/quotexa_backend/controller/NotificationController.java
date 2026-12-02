package com.quotexa_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.Notification;
import com.quotexa_backend.repository.NotificationRepository;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	
	@Autowired
	private NotificationRepository notificationRepository;
	

	@GetMapping("/{email}")
	public List<Notification> getNotification(@PathVariable String email){
		
		return notificationRepository.findByEmailOrderByCreatedAtDesc(email);
	}
	
	@GetMapping("/unread/{email}")
	public long getUnreadCount(@PathVariable String email) {
		
		return notificationRepository.countByEmailAndIsReadFalse(email);
	}
	
	@PutMapping("/read/{id}")
	public Notification markAsRead(@PathVariable Long id) {
		
		Notification notification = notificationRepository.findById(id).orElseThrow();
		
		notification.setRead(true);
		
		return notificationRepository.save(notification);
	}
	
	@PostMapping
	public Notification createNotification(@RequestBody Notification notification) {
		
		return notificationRepository.save(notification);
	}
	
}









