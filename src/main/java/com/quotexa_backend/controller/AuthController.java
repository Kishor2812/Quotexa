package com.quotexa_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quotexa_backend.dto.LoginRequest;
import com.quotexa_backend.dto.LoginResponse;
import com.quotexa_backend.dto.UserDto;
import com.quotexa_backend.entity.User;
import com.quotexa_backend.repository.UserRepository;
import com.quotexa_backend.service.EmailService;
import com.quotexa_backend.service.OtpService;
import com.quotexa_backend.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins="*")
public class AuthController {
    
	@Autowired
	private UserService userService;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private OtpService otpService;
	
	@Autowired
	private EmailService emailService;
	
	
	
	  // =========================
    // REGISTER
    // =========================
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody UserDto dto) {

        if (!otpService.isVerified(
                dto.getEmail())) {

            return ResponseEntity
                    .badRequest()
                    .body("Please Verify OTP First");
        }

        User user =
                userService.register(dto);

        otpService.removeVerification(
                dto.getEmail());

        return ResponseEntity.ok(user);
    }
    
    
    // =========================
    // SEND OTP
    // =========================
    
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestParam String email)
    {
    	
    	String otp=otpService.generateOtp(email);
    	
    	emailService.sendEmail(email,"Quotexa OTP Verification","Your OTP is: "+otp);
    	
    	return ResponseEntity.ok("OTP Send Successfully");
    }
    
    // =========================
    // VERIFY OTP
    // =========================

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(
    		@RequestParam String email,@RequestParam String otp)
    {
    	
    	boolean verified=otpService.verifyOtp(email, otp);
    	
    	if(verified)
    	{
    		return ResponseEntity.ok("OTP Verified");
    	}
    	
    	return ResponseEntity.badRequest().body("Invalid OTP");
    }
    
    // =========================
    // LOGIN
    // =========================

    
    @PostMapping("/login")
    public ResponseEntity<?> login(
    		@Valid @RequestBody LoginRequest request)
    {
    	String token=userService.login(request);
    	
    	User user=userRepository.findByEmail(request.getEmail())
    			.orElseThrow(()->new RuntimeException("User Not Found"));
    	
    	LoginResponse response=new LoginResponse(token,user.getEmail(),user.getRole());
    	
    	return ResponseEntity.ok(response);
    	
    }
    
    // =========================
    // UPDATE PROFILE
    // =========================

    @PutMapping("/update-profile")
    public ResponseEntity<?> updateProfile(
    		@RequestBody User updateUser)
    {
    	   User user=userRepository.findByEmail(updateUser.getEmail())
    			   .orElseThrow(()-> new RuntimeException("User Not Found"));
    	   
    	   if(updateUser.getFullName() == null || updateUser.getFullName().isBlank())
    	   {
    		   throw new RuntimeException("Full name is required");
    	   }
    	   if(updateUser.getMobile() == null || updateUser.getMobile().isBlank())
    	   {
    		   throw new RuntimeException("Mobile Number is required");
    	   }
    	   
    	   user.setFullName(updateUser.getFullName());
    	   user.setMobile(updateUser.getMobile());
    	   
    	   return ResponseEntity.ok(userRepository.save(user));
    }
    
    // =========================
    // ALL USERS
    // =========================

    @GetMapping("/all-users")
    public List<User> getAllUsers()
    {
    	 return userRepository.findAll();
    }
    
    // =========================
    // DELETE USER
    // =========================

    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id)
    {
    	   if(!userRepository.existsById(id))
    	   {
    		   return ResponseEntity.badRequest().body("User Not Found");
    	   }
    	   
    	   userRepository.deleteById(id);
    	   return ResponseEntity.ok("User Deleted Successfully");
    }
    
    
    
    
    
    


	
	
	
	
	
}
