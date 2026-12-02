package com.quotexa_backend.controller;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.entity.FileData;
import com.quotexa_backend.repository.FileRepository;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins="http://localhost:3000")
public class FileController {
	
	private static final String UPLOAD_DIR="C:/uploadFiles/";
	
	@Autowired
	private FileRepository fileRepository;
	
    // =========================
    // SAVE FILE RECORD
    // =========================
	
	@PostMapping("/save")
	public FileData saveFile(@RequestBody FileData file) {
		
		return fileRepository.save(file);
		
	}
	
    // =========================
    // USER FILES
    // =========================
	
	@GetMapping("/{email}")
	public List<FileData> getFiles(@PathVariable String email){
		
		return fileRepository.findByEmail(email);
	}
	
    // =========================
    // ALL FILES (ADMIN)
    // =========================
	
	
	@GetMapping("/all")
	public List<FileData> getAllFiles(){
		
		return fileRepository.findAll();
	}
	
    // =========================
    // FILE COUNT
    // =========================
	
	@GetMapping("/count/{email}")
	public long fileCount(@PathVariable String email) {
		return fileRepository.countByEmail(email);
	}
	
    // =========================
    // DELETE FILE
    // =========================
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteFile(@PathVariable Long id){
		
		FileData fileData=fileRepository.findById(id).orElse(null);
		
		if(fileData == null) {
			
			return ResponseEntity.badRequest().body("File Not Found");
			
		}
		
		// Delete the file from the file system
		
		if(fileData.getFilePath() != null) {
			
			File file=new File(fileData.getFilePath());
			
	   // Check if the file exists before attempting to delete it
			
			if(file.exists()) {
				file.delete();
			}
		}
		
		fileRepository.deleteById(id);
		
		return ResponseEntity.ok("File Deleted Successfully");
	}

}
