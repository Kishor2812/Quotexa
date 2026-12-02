 package com.quotexa_backend.service;

import java.io.ByteArrayOutputStream;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.quotexa_backend.entity.Quote;


@Service
public class PdfQuoteService {
	
	public byte[] generateQuotePdf(
			Quote quote) throws Exception{
		
		Document document=new Document();
		
		ByteArrayOutputStream out=new ByteArrayOutputStream();
		
		PdfWriter.getInstance(
				document,out);
		
		document.open();
		
		document.add(new Paragraph(" "));
		
		document.add(new Paragraph("=============================="));
		
		Font titleFont=new Font(
				Font.FontFamily.HELVETICA,
				18,Font.BOLD);
		
		Paragraph title=new Paragraph("QUOTEXA MANUFACTURING SERVICES",
				     titleFont);
		
		document.add(title);
		
		document.add(new Paragraph("Instant manufacturing Quotation"));
		
		document.add(new Paragraph("==================================="));
		
		document.add(new Paragraph(" "));
		
		document.add(new Paragraph("Quote Number :"
				+ quote.getInvoiceNumber()));
		
		document.add(new Paragraph("Date :"+java.time.LocalDateTime.now()));
		
		document.add(new Paragraph("Customer :"
				+quote.getEmail()));
		
		document.add(new Paragraph(" "));
		
		document.add(new Paragraph("PART DETAILS"));
		
		document.add(new Paragraph("--------------------------------"));
		
		document.add(new Paragraph("CAD File :"+ quote.getFileName()));
		
		document.add(new Paragraph("Material :"
				+ quote.getMaterial()));
		
		document.add(new Paragraph("Process :" 
				+quote.getProcessName()));
		
		document.add(new Paragraph("Quantity :" 
				+ quote.getQuantity()));
		
		document.add(new Paragraph("Complexity :" 
				+ quote.getComplexityLevel()));
		
		document.add(new Paragraph("Volume :" 
				+ quote.getVolume()));
		
		document.add(new Paragraph("Weight :" 
				+ quote.getWeight()));
		
		document.add(new Paragraph(" "));
		document.add(new Paragraph("COST BREAKDOWN"));
		
		document.add(new Paragraph("-------------------------------"));
		
		document.add(new Paragraph("Material Cost : ₹"
				+ quote.getManufacturingCost()));
		
		
		document.add(new Paragraph("Manufacturing Cost : ₹"
				+ String.format("%.2f",quote.getManufacturingCost())));
		
		document.add(new Paragraph("Profit Margin : ₹" 
				+ String.format("%.2f", quote.getProfitMargin()) ));
		
		document.add(new Paragraph("GST : ₹" 
				+String.format("%.2f",quote.getGstAmount())));
		
		document.add(new Paragraph(" "));
		
		document.add(new Paragraph("FINAL QUOTATION : ₹" 
				+ quote.getFinalAmount()));
		
		document.add(new Paragraph(" "));
		
		document.add(new Paragraph("TERMS & CONDITIONS"));
		
		document.add(new Paragraph("-------------------------------"));
		
		document.add(new Paragraph("1. Quote Valid Intil :"
				 + LocalDate.now().plusDays(30)));
		
		document.add(new Paragraph("2. Delivery starts after payment confirmation."));
		
		document.add(new Paragraph("3. manufacturring subject to CAD varification."));
		 
		document.add(new Paragraph("4. GST included in quotation."));
		
		document.close();
		
		return out.toByteArray();	
		
	}

}
