package com.quotexa_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.Quote;
import com.quotexa_backend.repository.QuoteRepository;
import com.quotexa_backend.service.InvoiceService;

@RestController
@RequestMapping("/api/invoice")
@CrossOrigin(origins="http://localhost:3000")
public class InvoiceController {
	
	
	@Autowired
	private QuoteRepository quoteRepository;
	
	@Autowired
	private InvoiceService invoiceService;
	
	
	@GetMapping("/{id}")
	public ResponseEntity<byte[]> generateInvoice(@PathVariable Long id)throws Exception{
		
		Quote quote = quoteRepository.findById(id).orElseThrow();
		
		byte[] pdf = invoiceService.generateInvoice(quote);
		
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=invoice_"+id+".pdf")
				.contentType(MediaType.APPLICATION_PDF)
				.body(pdf);
		
		
	}

}
