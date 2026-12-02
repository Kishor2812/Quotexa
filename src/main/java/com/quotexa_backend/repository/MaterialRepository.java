package com.quotexa_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quotexa_backend.entity.Material;

public interface MaterialRepository extends JpaRepository<Material,Long> {

	Optional<Material> findByMaterialName(String materialName);
}
