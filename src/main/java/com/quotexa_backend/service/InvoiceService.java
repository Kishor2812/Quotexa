package com.quotexa_backend.service;

import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.quotexa_backend.entity.Quote;

@Service
public class InvoiceService {

	public byte[] generateInvoice(Quote quote)throws Exception {
		
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		
		Document document = new Document();
		
		PdfWriter.getInstance(document, output);
		
		document.open();
		
		Font titleFont = new Font(Font.FontFamily.HELVETICA,20,Font.BOLD);
		
		Paragraph title = new Paragraph("QuoteXa",titleFont);
		
		title.setAlignment(Element.ALIGN_CENTER);
		
		document.add(title);
		
		document.add(new Paragraph(" "));
		
		document.add(new Paragraph("Invoice ID : "+quote.getId()));
		
		document.add(new Paragraph("Invoice Number : "+quote.getInvoiceNumber()));
		
		document.add(new Paragraph("Customer Email : "+quote.getEmail()));
		
		document.add(new Paragraph("File Name : "+quote.getFileName()));
		
		document.add(new Paragraph("Material : "+quote.getMaterial()));
		
		document.add(new Paragraph("Process : "+quote.getProcessName()));
		
		document.add(new Paragraph("Quantity : "+quote.getQuantity()));
		
		document.add(new Paragraph("Manufacturing Factor : "+quote.getManufacturingFactor()));
		
		document.add(new Paragraph("Delivery Days : "+quote.getDeliveryDays()));
		
		document.add(new Paragraph("Quotation Version : "+quote.getQuotationVersion()));
		
		document.add(new Paragraph("Final Amount : ₹"+quote.getFinalAmount()));
		
		document.add(new Paragraph("Payment Status : "+quote.getPaymentStatus()));
		
		document.close();
		
		return output.toByteArray();
		
		
		
	}
}

