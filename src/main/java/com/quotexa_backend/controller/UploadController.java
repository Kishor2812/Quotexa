package com.quotexa_backend.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.quotexa_backend.dto.StlMetrics;
import com.quotexa_backend.entity.CadAnalysis;
import com.quotexa_backend.entity.FileData;
import com.quotexa_backend.repository.CadAnalysisRepository;
import com.quotexa_backend.repository.FileRepository;
import com.quotexa_backend.service.BendDetectionService;
import com.quotexa_backend.service.ComplexityCalculationService;
import com.quotexa_backend.service.DfmAnalysisService;
import com.quotexa_backend.service.PartClassificationService;
import com.quotexa_backend.service.ProcessRecommendationService;
import com.quotexa_backend.service.ShapeRecognitionService;
import com.quotexa_backend.service.StlAnalysisService;



@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = "http://localhost:3000")
public class UploadController {

	private static final String UPLOAD_DIR="C:/uploadFiles/";
	
	@Autowired
	private FileRepository fileRepository;
	
	@Autowired
	private StlAnalysisService stlAnalysisService;
	
	@Autowired 
	private CadAnalysisRepository cadAnalysisRepository;
	
	@Autowired
	private ProcessRecommendationService processRecommendationService;
	
	@Autowired
	private PartClassificationService partClassificationService;
	
    @Autowired
    private ComplexityCalculationService complexityCalculationService;
	
	@Autowired
	private ShapeRecognitionService shapeRecognitionService;
	
	@Autowired
	private BendDetectionService bendDetectionService;
	
	@Autowired
	private DfmAnalysisService dfmAnalysisService;
	
	
    // ==========================
    // UPLOAD FILE
    // ==========================
	
	public ProcessRecommendationService getProcessRecommendationService() {
		
		return processRecommendationService;
	}
	
	public void setProcessRecommendationService(ProcessRecommendationService processRecommendationService)
	{
		
		this.processRecommendationService=processRecommendationService;
		
	}
	
	@PostMapping
	public ResponseEntity<?> uploadFile(
			
					@RequestParam("file") MultipartFile file,
					@RequestParam("email") String email
					)throws IOException
	{
		
		if(file.isEmpty()) {
			
			return ResponseEntity.badRequest().body("Please Select File");
			
		}
		
		String originalFileName = file.getOriginalFilename();
		
		if(originalFileName == null) {
			
			return ResponseEntity.badRequest().body("Invalid File");
			
		}
		
		String lowerFileName = originalFileName.toLowerCase();
		
		if(!(lowerFileName.endsWith(".stl") || lowerFileName.endsWith(".step")|| lowerFileName.endsWith(".stp")
			    || lowerFileName.endsWith(".pdf")) )
		
		{
			
			return ResponseEntity.badRequest().body(
					" Only STL,STEP,STP and PDF files are allowed");
			
		}
		
		if(file.getSize() > 20 * 1024 * 1024)
		{
			
			return  ResponseEntity.badRequest().body("Maximum file size is 20MB");
		}
		
		File uploadFolder = new File(UPLOAD_DIR);
		
		if(!uploadFolder.exists()) {
			
			uploadFolder.mkdirs();
		}
		
		String uniqueFileName = System.currentTimeMillis() +"_"+originalFileName;
	
		File destination = new File(UPLOAD_DIR + uniqueFileName);
		
		file.transferTo(destination);
		
		RestTemplate restTemplate = new RestTemplate();
		
		HttpHeaders headers=new HttpHeaders();
		
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		Map<String, String> requestBody = new HashMap<>();
		
		requestBody.put("filePath", destination.getAbsolutePath());
		
		HttpEntity<Map<String ,String>> requestEntity=new HttpEntity<>(requestBody,headers);
		
		Map cadResponse=restTemplate.postForObject(
				
				"http://localhost:5001/analyze",requestEntity,Map.class);
		
		System.out.println("CAD RESPONSE ="+cadResponse);
		
		
        // ==========================
        // STL ANALYSIS
        // ==========================
		
		
		double manufacturingFactor = 1.0;
		
		StlMetrics metrics = null;
		
		if(lowerFileName.endsWith(".stl")) {
			
			metrics = stlAnalysisService.analyze(destination);
			
			manufacturingFactor = metrics.getComplexityScore();
		}
		
        // ==========================
        // SAVE FILE DATA
        // ==========================
		
		FileData fileData = new FileData();
		
		fileData.setFileName(uniqueFileName);
		
		fileData.setFileType(file.getContentType());
		
		fileData.setFilePath(destination.getAbsolutePath());
		
		fileData.setFileSize(file.getSize());
		
		fileData.setManufacturingFactor(manufacturingFactor);
		
		fileData.setEmail(email);
		
		fileRepository.save(fileData);
		
		
		
		// ==========================
		// SAVE CAD ANALYSIS
		// ==========================
		
		CadAnalysis analysis = new CadAnalysis();
		
		analysis.setFileName(uniqueFileName);
		
		analysis.setEmail(email);
		
		
        // ==========================
        // CAD DATA FROM PYTHON
        // ==========================
		
		 analysis.setWidth(
	                Double.valueOf(
	                        cadResponse.get("width").toString()));

	        analysis.setHeight(
	                Double.valueOf(
	                        cadResponse.get("height").toString()));

	        analysis.setDepth(
	                Double.valueOf(
	                        cadResponse.get("depth").toString()));

	        analysis.setFaceCount(
	                Integer.valueOf(
	                        cadResponse.get("faceCount").toString()));

	        analysis.setEdgeCount(
	                Integer.valueOf(
	                        cadResponse.get("edgeCount").toString()));

	        analysis.setHoleCount(
	                Integer.valueOf(
	                        cadResponse.get("holeCount").toString()));

	        analysis.setSurfaceArea(
	                Double.valueOf(
	                        cadResponse.get("surfaceArea").toString()));

	        analysis.setVolume(
	                Double.valueOf(
	                        cadResponse.get("volume").toString()));
		
		

	        // ==========================
	        // COMPLEXITY CALCULATION
	        // ==========================

	        double complexityScore =
	                complexityCalculationService
	                        .calculateComplexity(
	                                analysis.getFaceCount(),
	                                analysis.getEdgeCount(),
	                                analysis.getHoleCount(),
	                                analysis.getSurfaceArea());

	        analysis.setComplexityScore(
	                complexityScore);
	        
	        String shapeType =
	                shapeRecognitionService
	                        .detectShape(
	                                analysis.getWidth(),
	                                analysis.getHeight(),
	                                analysis.getDepth(),
	                                analysis.getHoleCount(),
	                                analysis.getFaceCount());

	        analysis.setShapeType(
	                shapeType);
	        
	        int bendCount =
	                bendDetectionService
	                        .detectBends(
	                                shapeType,
	                                analysis.getFaceCount());

	        analysis.setBendCound(
	                bendCount);
	        
	        
	        List<String> feedback =
	                dfmAnalysisService.analyze(
	                        analysis.getDepth(),
	                        analysis.getHoleCount(),
	                        analysis.getBendCound(),
	                        analysis.getFaceCount());

	        analysis.setDfmFeedback(
	                String.join(", ", feedback));

	        System.out.println(
	                "DFM Feedback = "
	                + analysis.getDfmFeedback());
	        
	        

	        System.out.println(
	                "Bend Count = "
	                        + bendCount);
	        

	        System.out.println(
	                "Shape Type = "
	                        + shapeType);
	        // ==========================
	        // STL TRIANGLE COUNT
	        // ==========================
	        
	        if( metrics != null) {
	        	
	        	analysis.setTriangleCount(metrics.getTriangleCount());
	        }
	        else {
	        	
	        	analysis.setTriangleCount(0);
	        }
	        
	        // ==========================
	        // DEBUG LOGS
	        // ==========================
	        
	        System.out.println(
	                "Width = " + analysis.getWidth());

	        System.out.println(
	                "Height = " + analysis.getHeight());

	        System.out.println(
	                "Depth = " + analysis.getDepth());

	        System.out.println(
	                "Face Count = "
	                        + analysis.getFaceCount());

	        System.out.println(
	                "Edge Count = "
	                        + analysis.getEdgeCount());

	        System.out.println(
	                "Hole Count = "
	                        + analysis.getHoleCount());

	        System.out.println(
	                "Complexity Score = "
	                        + analysis.getComplexityScore());
	        
	        
	        // ==========================
	        // PART CLASSIFICATION
	        // ==========================
	        
	        String partCategory = partClassificationService.classifyPart(
	        		                                                         analysis.getWidth(),
	        		                                                         analysis.getHeight(),
	        		                                                         analysis.getDepth(),
	        		                                                         analysis.getFaceCount()
	        		                                                         
	        		                                                        );
	        
	        System.out.println("Part Category = "+partCategory);
	        
	        analysis.setPartCategory(partCategory);
	        
	        String recommendedProcess = processRecommendationService.recommendProcess(partCategory);
	        
	        
	        // ==========================
	        // MACHINING TIME
	        // ==========================
	        
	        double machiningTime;
	        
	        switch(recommendedProcess) {
	        
	        case "Laser Cutting":
	        	
	        	machiningTime = (analysis.getSurfaceArea() / 15000.0) + (analysis.getHoleCount() * 0.03);
	        	
	        	break;
	        	
	        case "CNC Machining":
	        	
	        	machiningTime = (analysis.getVolume() / 8000.0) + (analysis.getHoleCount() * 0.15) + (analysis.getComplexityScore() * 0.40);
	        	
	        	break;
	        	
	        case "3D Printing":
	        	
	        	machiningTime = (analysis.getVolume() / 3000.0) + (analysis.getComplexityScore() * 0.30);
	        	
	        	break;
	        	
	        case "Sheet Metal":
	        	
	        	machiningTime = (analysis.getSurfaceArea() / 6000.0) + (analysis.getBendCound() * 0.25);
	        	
	        	break;
	        	
	        	default:
	        		
	        	machiningTime = analysis.getComplexityScore();
	        }
	        
	        analysis.setEstimatedMachiningTime(Math.round(machiningTime * 100.0) /100.0);
	        
	        analysis.setRecommendedProcess(recommendedProcess);
	        
	        // ==========================
	        // SAVE CAD ANALYSIS
	        // ==========================
	        
	        cadAnalysisRepository.save(analysis);
	        
	        // ==========================
	        // RESPONSE
	        // ==========================
	        
	        Map<String ,Object> response = new HashMap<>();
	        
	        response.put("fileName", uniqueFileName);
	        
	        response.put("manufacturingFactor", manufacturingFactor);
	        
	        response.put("recommendedProcess", recommendedProcess);
	        
	        response.put("message", "File Uploaded Successfully");
	        
	        return ResponseEntity.ok(response);
		
		
	
		
	}
	
    // ==========================
    // DOWNLOAD FILE
    // ==========================

    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String fileName)
            throws IOException {

        Path path =
                Paths.get(
                        UPLOAD_DIR
                                + fileName);

        Resource resource =
                new UrlResource(
                        path.toUri());

        if (!resource.exists()) {

            return ResponseEntity
                    .notFound()
                    .build();
        }

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\""
                                + resource.getFilename()
                                + "\"")

                .body(resource);
    }
    

}