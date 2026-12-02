package com.quotexa_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;
	
	@Value("${spring.mail.username}")
	private String fromEmail;
	
	public void sendEmail(String to,String subject,String message)
	{
		try {
			SimpleMailMessage mail=new SimpleMailMessage();
			
			mail.setFrom(fromEmail);
			
			mail.setTo(to);
			
			mail.setSubject(subject);
			
			mail.setText(message);
			
			mailSender.send(mail);
		}catch(Exception e)
		{
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}
	
	
}
