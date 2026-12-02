package com.quotexa_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class QuoteEmailService {
	
	@Autowired
	private JavaMailSender mailSender;
	
	public void sendQuoteEmail(
			String email,
			byte[] pdfData)throws Exception{
		
		MimeMessage message=mailSender.createMimeMessage();
		
		MimeMessageHelper helper=new MimeMessageHelper(message,true);
		
		helper.setTo(email);
		
		helper.setFrom("kishorravichandran28@gmail.com");
		
		helper.setSubject("Quotexa Manufacturing Quotation");
		
		 String body =
	                "Dear Customer,\n\n" +

	                "Thank you for choosing Quotexa.\n\n" +

	                "Your manufacturing quotation has been successfully generated.\n\n" +

	                "The quotation PDF is attached to this email.\n\n" +

	                "Please review the quotation carefully. If you approve the quotation, you can log in to your Quotexa account and continue with the manufacturing process.\n\n" +

	                "If you have any questions, please contact our support team.\n\n" +

	                "Thank you for choosing Quotexa Manufacturing Platform.\n\n" +

	                "Regards,\n" +
	                "Quotexa Team\n" +
	                "📧 support@quotexa.com\n" +
	                "🌐 www.quotexa.com";

	        helper.setText(body);

	        helper.addAttachment(
	                "Quotexa.pdf",
	                new ByteArrayResource(pdfData));

	        mailSender.send(message);

		
	}

}
