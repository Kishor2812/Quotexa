package com.quotexa_backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="cad_analysis")
public class CadAnalysis {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String fileName;
	
	private Double volume;
	
	private Double surfaceArea;
	
	private Double width;
	
	private Double height;
	
	private Double depth;
	
	private Integer faceCount;
	
	private Integer edgeCount;
	
	private Double complexityScore;
	
	private String email;
	
	private Integer triangleCount;
	
	private Double estimatedMachiningTime;
	
	private String recommendedProcess;
	
	private String partCategory;
	
	private Integer holeCount;
	
	private String shapeType;
	
	private Integer bendCound;
	
	private String dfmFeedback;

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

	public Double getVolume() {
		return volume;
	}

	public void setVolume(Double volume) {
		this.volume = volume;
	}

	public Double getSurfaceArea() {
		return surfaceArea;
	}

	public void setSurfaceArea(Double surfaceArea) {
		this.surfaceArea = surfaceArea;
	}

	public Double getWidth() {
		return width;
	}

	public void setWidth(Double width) {
		this.width = width;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getDepth() {
		return depth;
	}

	public void setDepth(Double depth) {
		this.depth = depth;
	}

	public Integer getFaceCount() {
		return faceCount;
	}

	public void setFaceCount(Integer faceCount) {
		this.faceCount = faceCount;
	}

	public Integer getEdgeCount() {
		return edgeCount;
	}

	public void setEdgeCount(Integer edgeCount) {
		this.edgeCount = edgeCount;
	}

	public Double getComplexityScore() {
		return complexityScore;
	}

	public void setComplexityScore(Double complexityScore) {
		this.complexityScore = complexityScore;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getTriangleCount() {
		return triangleCount;
	}

	public void setTriangleCount(Integer triangleCount) {
		this.triangleCount = triangleCount;
	}

	public Double getEstimatedMachiningTime() {
		return estimatedMachiningTime;
	}

	public void setEstimatedMachiningTime(Double estimatedMachiningTime) {
		this.estimatedMachiningTime = estimatedMachiningTime;
	}

	public String getRecommendedProcess() {
		return recommendedProcess;
	}

	public void setRecommendedProcess(String recommendedProcess) {
		this.recommendedProcess = recommendedProcess;
	}

	public String getPartCategory() {
		return partCategory;
	}

	public void setPartCategory(String partCategory) {
		this.partCategory = partCategory;
	}

	public Integer getHoleCount() {
		return holeCount;
	}

	public void setHoleCount(Integer holeCount) {
		this.holeCount = holeCount;
	}

	public String getShapeType() {
		return shapeType;
	}

	public void setShapeType(String shapeType) {
		this.shapeType = shapeType;
	}

	public Integer getBendCound() {
		return bendCound;
	}

	public void setBendCound(Integer bendCound) {
		this.bendCound = bendCound;
	}

	public String getDfmFeedback() {
		return dfmFeedback;
	}

	public void setDfmFeedback(String dfmFeedback) {
		this.dfmFeedback = dfmFeedback;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
