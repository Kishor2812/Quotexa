package com.quotexa_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quotexa_backend.entity.CadAnalysis;


@Repository
public interface CadAnalysisRepository
        extends JpaRepository<CadAnalysis, Long> {

    Optional<CadAnalysis>
    findByFileName(String fileName);
    
}
