package com.quotexa_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.quotexa_backend.entity.Manufacturer;

@Repository
public interface ManufacturerRepository extends JpaRepository<Manufacturer,Long>{

	List<Manufacturer> findByCapability(String capability);
	
	
}
