package com.quotexa_backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="files")
public class FileData {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable=false)
    private String fileName;
    
    @Column(nullable=false)
    private String fileType;
    
    @Column(nullable=false)
    private String filePath;
    
    @Column(nullable=false)
    private Long fileSize;
    
    @Column(nullable=false)
    private String email;
    
    private LocalDateTime uploadedAt=LocalDateTime.now();
    
    private Double manufacturingFactor;
    
    public FileData() {
    	
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public Long getFileSize() {
		return fileSize;
	}

	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(LocalDateTime uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

	public Double getManufacturingFactor() {
		return manufacturingFactor;
	}

	public void setManufacturingFactor(Double manufacturingFactor) {
		this.manufacturingFactor = manufacturingFactor;
	}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

	
	

}
