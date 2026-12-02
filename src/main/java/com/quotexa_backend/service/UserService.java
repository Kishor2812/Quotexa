package com.quotexa_backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.quotexa_backend.dto.LoginRequest;
import com.quotexa_backend.dto.UserDto;
import com.quotexa_backend.entity.User;
import com.quotexa_backend.jwt.JwtUtil;
import com.quotexa_backend.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	 // =========================
    // REGISTER
    // =========================

	public User register(UserDto dto)
	{
		if(dto.getFullName() == null || dto.getFullName().trim().isEmpty())
		{
			throw new RuntimeException("Full Name is required");
		}
		
		if(dto.getMobile() ==null || dto.getMobile().trim().isEmpty())
		{
			throw new RuntimeException("Mobile Number is required");
		}
		
		if(dto.getEmail() == null || dto.getEmail().trim().isEmpty())
		{
			throw new RuntimeException("Email is required");
		}
		
		if(dto.getPassword() == null || dto.getPassword().length()<6)
		{
			throw new RuntimeException("Password must be at least 6 characters");
			
		}
		
		if(userRepository.existsByEmail(dto.getEmail()))
		{
			throw new RuntimeException("Email Already Registered");
		}
		
		User user=new User();
		
		user.setFullName(dto.getFullName().trim());
		
		user.setMobile(dto.getMobile().trim());
		
		user.setEmail(dto.getEmail().trim().toLowerCase());
		
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		
		user.setRole("USER");
		
		return userRepository.save(user);
	}
	
    // =========================
    // LOGIN
    // =========================

	public String login(LoginRequest request)
	{
		
		if(request.getEmail()==null || request.getEmail().trim().isEmpty())
		{
			throw new RuntimeException("Email is required");
			
		}
		
		if(request.getPassword()==null || request.getPassword().trim().isEmpty())
		{
			throw new RuntimeException("Passwor is required");
		}
		
		Optional<User> optionalUser=userRepository.findByEmail(
				request.getEmail().trim().toLowerCase());
		
		if(optionalUser.isEmpty())
		{
			throw new RuntimeException("Invalid Email or Password");
		}
		
		User user=optionalUser.get();
		
//		System.out.println("User Password: "+user.getPassword());
//		System.out.println("Request Password: "+request.getPassword());
//		
//		
//		String encoded =
//			    passwordEncoder.encode("123456");
//		System.out.println("Encoded Password: "+encoded);
		
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword()))
		{
			
			throw new RuntimeException("Invalid Email or Password");
		}
		
		return jwtUtil.generateToken(user.getEmail());
	}
	

}








