package com.quotexa_backend.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quotexa_backend.entity.FileData;

@Repository
public interface FileRepository extends JpaRepository<FileData,Long>
{
    List<FileData> findByEmail(String email);
    
    List<FileData> findByFileNameContaining(String fileName);
    
    long countByEmail(String email);
    
    FileData findByFileName(String fileName);
}
