package com.quotexa_backend.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.dto.QuotePreviewResponse;
import com.quotexa_backend.entity.CadAnalysis;
import com.quotexa_backend.entity.FileData;
import com.quotexa_backend.entity.Manufacturer;
import com.quotexa_backend.entity.Notification;
import com.quotexa_backend.entity.Order;
import com.quotexa_backend.entity.Quote;
import com.quotexa_backend.entity.UserAddress;
import com.quotexa_backend.repository.CadAnalysisRepository;
import com.quotexa_backend.repository.FileRepository;
import com.quotexa_backend.repository.ManufacturerRepository;
import com.quotexa_backend.repository.NotificationRepository;
import com.quotexa_backend.repository.OrderRepository;
import com.quotexa_backend.repository.QuoteRepository;
import com.quotexa_backend.repository.UserAddressRepository;
import com.quotexa_backend.service.DeliveryPricingService;
import com.quotexa_backend.service.EmailService;
import com.quotexa_backend.service.ManufacturerMatchingService;
import com.quotexa_backend.service.ManufacturingCostService;
import com.quotexa_backend.service.ManufacturingSetupCostService;
import com.quotexa_backend.service.MaterialCostService;
import com.quotexa_backend.service.PdfQuoteService;
import com.quotexa_backend.service.QuoteCalculationService;
import com.quotexa_backend.service.QuoteEmailService;
@RestController
@RequestMapping("/api/quotes")
@CrossOrigin(origins="http://localhost:3000")
public class QuoteController {
	
	
	@Autowired
	private QuoteRepository quoteRepository;

	@Autowired
	private NotificationRepository notificationRepository;

	@Autowired
	private EmailService emailService;

	@Autowired
	private QuoteCalculationService quoteCalculationService;

	@Autowired
	private ManufacturingCostService manufacturingCostService;

	@Autowired
	private FileRepository fileRepository;

	@Autowired
	private ManufacturerRepository manufacturerRepository;

	@Autowired
	private CadAnalysisRepository cadAnalysisRepository;

	@Autowired
	private PdfQuoteService pdfQuoteService;

	@Autowired
	private QuoteEmailService quoteEmailService;

	@Autowired
	private MaterialCostService
	        materialCostService;

	@Autowired
	private ManufacturerMatchingService
	        manufacturerMatchingService;

	@Autowired
	private ManufacturingSetupCostService
	        manufacturingSetupCostService;

	@Autowired
	private DeliveryPricingService
	        deliveryPricingService;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private UserAddressRepository userAddressRepository;


	//===========================
	//SAVE QUOTE
	//===========================

	@PostMapping("/save")
	public Quote saveQuote(
			@RequestBody Quote quote)throws Exception{
		
		System.out.println("Save Quote API Hit");
		
		quote.setStatus("Pending");
		quote.setPaymentStatus("Pending");
		quote.setOrderStatus("Waiting");
		quote.setPaymentMethod("Cash On Delivery");
		
		FileData fileData=fileRepository.findByFileName(quote.getFileName());
		
		if(fileData !=null && fileData.getManufacturingFactor() != null)
		{
			quote.setManufacturingFactor(fileData.getManufacturingFactor());
			
		}
		else {
			quote.setManufacturingFactor(1.0);
		}
		
		System.out.println("Quote File Name: "+quote.getFileName());
		
		 CadAnalysis analysis = cadAnalysisRepository.findByFileName(
				        quote.getFileName())
		                 .orElseThrow(
		                         () -> new RuntimeException(
		                                 "CAD Analysis Not Found"));
		 
		System.out.println("Inside Save Quote");
		
		List<Manufacturer> matchingManufacturers=manufacturerMatchingService.getMatchingManufacturers(analysis.getRecommendedProcess());
		
		 System.out.println(
		         "Matching Manufacturers = "
		                 + matchingManufacturers.size());

		 if(!matchingManufacturers.isEmpty())
		 {
			
			 Manufacturer manufacturer=matchingManufacturers.get(0);
			 
			 quote.setManufacturerId(manufacturer.getId());
			 
			 quote.setManufacturerName(manufacturer.getCompanyName());
			 
			 System.out.println("Assigned Manufacturer ="+manufacturer.getCompanyName());
		 }
		 
		 else {
			 System.out.println("No Manufacturer Found");
			 
		 }
		 
		    // ===========================
		    // PRICE CALCULATION
		    // ===========================

		 double manufacturingCost=manufacturingCostService
				 .calculateCost(
						 analysis.getVolume(),
						 analysis.getSurfaceArea(),
						 analysis.getHoleCount(),
						
						 analysis.getRecommendedProcess(),
						 
						 quote.getQuantity());
		 
		
		 double bendCost = analysis.getBendCound() * 15;
		 
		// double holeCost = analysis.getHoleCount() * 10;
		 
		 manufacturingCost = manufacturingCost + bendCost ;
		 
		 System.out.println("Manufacturing Cost = "+manufacturingCost);
		 
		 double setupCost = manufacturingSetupCostService.getSetupCost(
				 
				 analysis.getRecommendedProcess());
		 
		 manufacturingCost = manufacturingCost + setupCost;
		 
		 quote.setProcessName(analysis.getRecommendedProcess());
		
		
		    // ===========================
		    // WEIGHT CALCULATION
		    // ===========================
		 
		 double density = materialCostService.getDensity(
				 quote.getMaterial());
		 
		 double weight=(analysis.getVolume() * density)/1000000.0;
		 
		 quote.setWeight(weight);
		 
		 double ratePerKg=materialCostService.getCostPerKg(
				 quote.getMaterial());
		 
		 double materialCost= weight * ratePerKg;
		 
		 materialCost = materialCost * 1.10;
		 
		    // ===========================
		    // COMPLEXITY
		    // ===========================

		 String complexityLevel = quoteCalculationService.getComplexityLevel(
				 analysis.getComplexityScore());
		 
		 quote.setComplexityLevel(complexityLevel);
		 
		    // ===========================
		    // VOLUME
		    // ===========================

		 quote.setVolume(analysis.getVolume());
		 
		    // ===========================
		    // COST BREAKDOWN
		    // ===========================

		 double profitMargin = (materialCost + manufacturingCost) * 0.30;
		 
		 double subtotal = materialCost + manufacturingCost + profitMargin;
		 
		 double gstAmount = subtotal * 0.18;
		 
		 double finalAmount = materialCost 
				              + manufacturingCost
				              + profitMargin
				              +gstAmount;
		 
		 finalAmount = finalAmount * quote.getManufacturingFactor();
		 
		 double deliveryMultiplier = deliveryPricingService.getMultiplier(
				                       quote.getDeliveryType());
		 
		 finalAmount = finalAmount * deliveryMultiplier;
		 
		 if(weight > 20)
		 {
			 finalAmount += 500;
		 }
		 else if(weight > 5)
		 {
			 finalAmount += 250;
		 }
		 else if(weight > 1)
		 {
			 finalAmount += 100;
		 }
		 
		 if(finalAmount < 500)
		 {
			 finalAmount = 500;
		 }
				 
//		 double discount = 0;
//		 
//		 if(quote.getQuantity() >= 100)
//		 {
//			 discount=0.15;
//		 }
//		 else if(quote.getQuantity() >= 50)
//		 {
//			 discount = 0.10;
//		 }
//		 else if(quote.getQuantity() >= 10)
//		 {
//			 discount = 0.05;
//		 }
//		 
//		 finalAmount = finalAmount-(finalAmount * discount);
		 
		 finalAmount = Math.round(finalAmount * 100.0)/100.0;
		 
		 quote.setPrice(finalAmount);
		 
		 quote.setFinalAmount(finalAmount);
		 
		 quote.setMaterialCost(materialCost);
		 
		 quote.setManufacturingCost(manufacturingCost);
		 
		 quote.setSetupCost(setupCost);
		 
		 quote.setBendCost(bendCost);
		 
		 quote.setProfitMargin(profitMargin);
		 
		 quote.setGstAmount(gstAmount);
		 
		 //quote.setFinalAmount(finalAmount);
		 
		 
		    // ===========================
		    // QUOTE INFO
		    // ===========================

		 quote.setInvoiceNumber("INV-"
				                     +System.currentTimeMillis());
		 
		 quote.setDeliveryDays(deliveryPricingService.getDays(
				          quote.getDeliveryType()));
		 
		 quote.setQuotationVersion(1);

		 // ===========================
		 // SAVE USER ADDRESS
		 // ===========================

		 UserAddress address = userAddressRepository
				 .findByEmail(quote.getEmail()).orElse(new UserAddress());
		 
		 address.setEmail(quote.getEmail());
		 
	
		 
		 address.setCompany(quote.getCompany());
		 
		 address.setAddressLine1(quote.getAddressLine1());
		 
		 address.setAddressLine2(quote.getAddressLine2());
		 
		 address.setCity(quote.getCity());
		 
		 address.setState(quote.getState());
		 
		 address.setCountry(quote.getCountry());
		 
		 address.setPincode(quote.getPincode());
		 
		 userAddressRepository.save(address);
		
		
		
		    // ===========================
		    // SAVE
		    // ===========================

		 Quote savedQuote=quoteRepository.save(quote);
		 

		    // ===========================
		    // PDF GENERATION
		    // ===========================

		 byte[] pdf=pdfQuoteService.generateQuotePdf(savedQuote);
		 
		    // ===========================
		    // EMAIL PDF
		    // ===========================

		 quoteEmailService.sendQuoteEmail(savedQuote.getEmail(), pdf);
		 
		 
		 return savedQuote;
		
	}
	
	// ===========================
	// ALL QUOTES
	// ===========================
	 @GetMapping("/all")
	 public List<Quote> getAllQuotes() {

	     return quoteRepository.findAll();
	 }
	 
	// ===========================
	// APPROVE QUOTE
	// ===========================
	 
	 @PutMapping("/approve/{id}")
	 public Quote approveQuote(@PathVariable Long id)
	 {
		 Quote quote=quoteRepository.findById(id).orElseThrow(() -> new RuntimeException("Quote Not Found"));
		 
		 quote.setStatus("Approved");
		 quote.setOrderStatus("In Production");
		 
		 Notification notification=new Notification();
		 
		 notification.setEmail(quote.getEmail());
		 
		 notification.setMessage("Your Quote # "+quote.getId()+" has been Approved");
		 
		 notificationRepository.save(notification);
		 
		 
		 emailService.sendEmail(quote.getEmail(), "Quote Approved","Your Quote #" + quote.getId()+" has been approved.");
		 
		 return quoteRepository.save(quote);
	 }
	 
	 
	// ===========================
	// REJECT QUOTE
	// ===========================
	 @PutMapping("/reject/{id}")
	 public Quote rejectQuote(@PathVariable Long id)
	 {
		 Quote quote=quoteRepository.findById(id).orElseThrow(()-> new RuntimeException("Quote Not Found"));
		 
		 quote.setStatus("Rejected");
		 
		 Notification notification=new Notification();
		 
		 notification.setEmail(quote.getEmail());
		 
		 notification.setMessage("Your Quote # "+ quote.getId()+" has been rejected");
		 
		 notificationRepository.save(notification);
		 
		 emailService.sendEmail(quote.getEmail(),"Quote Rejected", "Your Quote # "+quote.getId()+" has been rejected");
		 
		
		 return quoteRepository.save(quote);
		 
		 
	 }
	 
	// ===========================
	// UPDATE PRICE
	// ===========================
	 
	 
	 @PutMapping("/price/{id}/{price}")
	 public Quote updatePrice(@PathVariable Long id,@PathVariable Double price)
	 {
		 
		 Quote quote=quoteRepository.findById(id).orElseThrow(()-> new RuntimeException("Quote Not Found"));
		 
		 double finalAmount=Math.round(price * 100.0)/100.0;
		 
		 quote.setPrice(finalAmount);
		 
		 quote.setFinalAmount(finalAmount);
		 
		 Notification notification=new Notification();
		 
		 notification.setEmail(quote.getEmail());
		 
		 notification.setMessage("Price Updated for Quote # "+quote.getId()+" : ₹"+price);
		 
		 notificationRepository.save(notification);
		 
		 return quoteRepository.save(quote);
	 }
	 
	// ===========================
	// ACCEPT QUOTE
	// ===========================
	 
	 @PutMapping("/{id}/Accepted")
	 public Quote acceptQuote(@PathVariable Long id)
	 {
		 Quote quote=quoteRepository.findById(id).orElseThrow(()-> new RuntimeException("Quote Not Found"));
		 
		 quote.setStatus("Accepted");
		 quote.setPaymentMethod("Cash On Delivery");
		 quote.setPaymentStatus("Pending");
		 quote.setOrderStatus("Created");
		 
		 Notification notification=new Notification();
		 
		 notification.setEmail(quote.getEmail());
		 
		 notification.setMessage("You Accepted Quote #"+quote.getId());
		 
		 notificationRepository.save(notification);
		 
		 
		    // ==========================
		    // CREATE ORDER
		    // ==========================
		 
		 if(orderRepository.findByQuoteId(quote.getId()).isEmpty())
		 {
			 Order order=new Order();
			 
			 order.setQuoteId(quote.getId());
			 
			 order.setCustomerEmail(quote.getEmail());
			 
			 order.setManufacturerName(quote.getManufacturerName());
			 
			 order.setOrderStatus("Created");
			 
			 orderRepository.save(order);
		 }
		 
		 return quoteRepository.save(quote);
	 }
	 
	 
	// ===========================
	// PAYMENT
	// ===========================
	 
	 @PutMapping("/pay/{id}")
	 public Quote makePayment(@PathVariable Long id)
	 {
		 
		 Quote quote=quoteRepository.findById(id).orElseThrow(()-> new RuntimeException("Quote Not Found"));
		 
		 quote.setPaymentStatus("Paid");
		 
		 Notification notification=new Notification();
		 
		 notification.setEmail(quote.getEmail());
		 
		 notification.setMessage("Payment Successfully for Quote # "+quote.getId());
		 
		 notificationRepository.save(notification);
		 
		 return quoteRepository.save(quote);
	 }
	 
	 
	//===========================
	//ORDER STATUS
	//===========================
	 
	 @PutMapping("/order-status/{id}/{status}")
	 public Quote updateOrderStatus(@PathVariable Long id,@PathVariable String status)
	 {
		 
		 //Find Quote
		 Quote quote=quoteRepository.findById(id).orElseThrow(()-> new RuntimeException("Quote Not Found"));
		 
		 //update Quote table
		 quote.setOrderStatus(status);
		 
		 Quote savedQuote=quoteRepository.save(quote);
		 
		 
		 // ===========================
		 // UPDATE ORDER TABLE
		 // ===========================
		 
		 Order order=orderRepository.findByQuoteId(id).orElse(null);
		 
		 if(order != null)
		 {
			 order.setOrderStatus(status);
			 
			 switch(status)
			 {
			 
			 case "Quantity Check":
				 order.setQcCompletedAt(LocalDateTime.now());
				 break;
				
			 case "Shipped":
				 order.setShippedAt(LocalDateTime.now());
				 
				 if(order.getTrackingNumber() == null)
				 {
					 order.setTrackingNumber("TRK"+System.currentTimeMillis());
				 }
				 
				 if(order.getCourierName() == null)
				 {
					 order.setCourierName("BlueDart");
				 }
				 
				 order.setEstimatedDeliveryDate(LocalDate.now().plusDays(5));
				 
				 break;
				 
			 case "Delivered":
				 order.setDeliveredAt(LocalDateTime.now());
				 break;
			 }
			 
			 orderRepository.save(order);
		 }
		 
		 // ===========================
		 // NOTIFICATION
		 // ===========================
		 
		 Notification notification=new Notification();
		 
		 notification.setEmail(quote.getEmail());
		 
		 notification.setMessage("Order Status Updated to: "+ status);
		 
		 notificationRepository.save(notification);
		 
		 return savedQuote;
		 
	 }
	 
	// ===========================
	// DASHBOARD COUNTS
	// ===========================
	 
	 @GetMapping("/count")
	 public long getTotalQuotes()
	 {
		 return quoteRepository.count();
	 }
	 
	 @GetMapping("/approved-count")
	 public long approvedCount()
	 {
		 return quoteRepository.countByStatus("Approved");
	 }
	 
	 @GetMapping("/rejected-count")
	 public long rejectedCount()
	 {
		 return quoteRepository.countByStatus("Rejected");
	 }
	 
	 @GetMapping("/pending-count")
	 public long pendingCount()
	 {
		 return quoteRepository.countByStatus("Pending");
	 }
	 
	// ===========================
	// USER DASHBOARD COUNTS
	// ===========================
	 
	 @GetMapping("/user-count/{email}")
	 public long userQuoteCount(@PathVariable String email)
	 {
		 return quoteRepository.countByEmail(email);
	 }
	 
	 @GetMapping("/approved-count/{email}")
	 public long approvedCountByUser(@PathVariable String email)
	 {
		 return quoteRepository.countByEmailAndStatus(email,"Approved");
	 }
	 
	 @GetMapping("/rejected-count/{email}")
	 public long rejectedCountByUser(@PathVariable String email)
	 {
		 return quoteRepository.countByEmailAndStatus(email, "Rejected");
	 }
	 
	 @GetMapping("/pending-count/{email}")
	 public long pendingCountByUser(@PathVariable String email)
	 {
		 return quoteRepository.countByEmailAndStatus(email, "Pending");
	 }
	 
	 
	// ===========================
	// NOTIFICATIONS
	// ===========================
	 
	 @GetMapping("/notification/{email}")
	 public List<Notification> getNotifications(@PathVariable String email)
	 {
		 
		 return notificationRepository.findByEmailOrderByCreatedAtDesc(email);
		 
	 }
	 
	 //============================
	 // ASSIGN MANUFACTURER
	 //============================
	 
	 @PutMapping("/assign/{quoteId}/{manufacturerId}")
				public Quote assignManufacturer(
				        @PathVariable Long quoteId,
				        @PathVariable Long manufacturerId) {

				    Quote quote =quoteRepository
				                    .findById(quoteId)
				                    .orElseThrow();

				    Manufacturer m =manufacturerRepository
				                    .findById(
				                            manufacturerId)
				                    .orElseThrow();

				    quote.setManufacturerId(m.getId());

				    quote.setManufacturerName( m.getCompanyName());
				    
				    quote.setOrderStatus("Assigned");
				    
				    Notification notification =new Notification();

				    notification.setEmail(quote.getEmail());

				    notification.setMessage("Manufacturer " + m.getCompanyName()
				            + " assigned to Quote #"
				            + quote.getId());

				    notificationRepository.save( notification);

				    return quoteRepository.save(quote);
				}
	 
	 
	 //===========================
	 // GET MANUFACTURER ORDERS
	 //===========================
	 
	 @GetMapping("/manufacturer/{id}")
	 public List<Quote> getManufacturerOrders(@PathVariable Long id)
	 {
		 return quoteRepository.findByManufacturerId(id);
	 }
	 
	 //===========================
	 // DOWNLOAD QUOTE PDF
	 //===========================
	 
	 @GetMapping("/pdf/{id}")
	 public ResponseEntity<byte[]> downloadQuotePdf(@PathVariable Long id)throws Exception
	 {
		 Quote quote=quoteRepository.findById(id).orElseThrow(()-> new RuntimeException("Quote Not Found"));
		 
		 byte[] pdf=pdfQuoteService.generateQuotePdf(quote);
		 
		 return ResponseEntity.ok()
				 .header("Content-Disposition", "attachment;filename=quote.pdf")
				 .header("Content-Type", "application/pdf").body(pdf);
	 }
	 
	 //===========================
	 // QUOTE PREVIEW
	 //===========================
	 
	 @GetMapping("/preview")
	 public QuotePreviewResponse previewQuote(
			 
			 @RequestParam String material,
			 @RequestParam String process,
			 @RequestParam Integer quantity,
			 @RequestParam Double volume,
			 @RequestParam(defaultValue = "0") Double surfaceArea,
			 @RequestParam(defaultValue = "0") Integer holeCount,
			 @RequestParam(defaultValue= "Standard") String deliverType
			 ) {
		 
		 //Material
		 
		 double density=materialCostService.getDensity(material);
		 
		 double weight=(volume * density) / 1000000.0;
		 
		 double ratePerKg = materialCostService.getCostPerKg(material);
		 
		 double materialCost= weight * ratePerKg;
		 
		 //Manufacturing Cost
		 
		 double manufacturingCost =manufacturingCostService.calculateCost(volume, surfaceArea, holeCount, process, quantity);
		 
		 //Setup Cost
		 
		 double setupCost = manufacturingSetupCostService.getSetupCost(process);
		 
		 manufacturingCost += setupCost;
		 
		 //Deliver
		 
		 double deliveryMultiplier=deliveryPricingService.getMultiplier(deliverType);
		 
		 manufacturingCost *= deliveryMultiplier;
		 
		 //Profit
		 
		 double profitMargin = (materialCost + manufacturingCost) * 0.30;
		 
		 //Gst
		 
		 double subtotal = materialCost + manufacturingCost + profitMargin;
		 
		 double gst = subtotal * 0.18;
		 
		 double finalAmount = subtotal + gst;
		 
		 QuotePreviewResponse response = new QuotePreviewResponse();
		 
		 response.setMaterialCost(materialCost);
		 response.setManufacturingCost(manufacturingCost);
		 response.setProfitMargin(profitMargin);
		 response.setGstAmount(gst);
		 response.setFinalAmount(finalAmount);
		 
		 return response;
	 
	 }
	 
	 //===========================
	 // GET CUSTOMER QUOTES
	 //===========================
	 
	 @GetMapping("/customer/{email}")
	 public List<Quote> getCustomerQuotes(@PathVariable String email)
	 {
		 return quoteRepository.findByEmail(email);
	 }
	 
}
