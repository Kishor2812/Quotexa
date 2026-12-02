package com.quotexa_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quotexa_backend.entity.UserAddress;

@Repository
public interface UserAddressRepository extends JpaRepository<UserAddress,Long>  {
	
        //Find address by email
	
	Optional<UserAddress> findByEmail(String email);
	
    //Check Whether address already exists
	
	boolean existsByEmail(String email);
}
