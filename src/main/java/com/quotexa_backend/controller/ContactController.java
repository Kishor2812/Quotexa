package com.quotexa_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.dto.ContactRequest;
import com.quotexa_backend.service.EmailService;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

	@Autowired
	private EmailService emailService;
	
	@Value("${spring.mail.username}")
	private String fromEmail;
	
	
	@PostMapping
	public String sendMessage(@RequestBody ContactRequest request) {
		
		String subject = "New Contact Form Message";
		
		String body = "Name :" + request.getName() +"\n\n"
				    + "Email :"+ request.getEmail()+"\n\n"
				    + "Message :\n"
				    +request.getMessage();
		
		
		emailService.sendEmail(fromEmail, subject, body);
		
		
		return "Message Sent Successfully";
		
	}
}













