package com.quotexa_backend.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

@Service
public class OtpService {
           
	private final Map<String,String> otpMap=new HashMap<>();
	
	private final Set<String> verifiedEmails=
			new HashSet<>();
	
	//Generate Otp
	
	public String generateOtp(String email)
	{
		String otp=String.valueOf((int)(Math.random()
				*900000 + 100000));
		
		otpMap.put(email.trim().toLowerCase(),otp);
		
		return otp;
	}
	
	//VerifyOtp
	
	public boolean verifyOtp(String email,String otp)
	{
		String key=email.trim().toLowerCase();
		
		String storedOtp=otpMap.get(key);
		
		if(storedOtp == null)
		{
			return false;
		}
		
		if(storedOtp.equals(otp))
		{
			verifiedEmails.add(key);
			
			otpMap.remove(key);
			
			return true;
		}
		return false;
	}
	
	public boolean isVerified(String email)
	{
		return verifiedEmails.contains(email.trim().toLowerCase());
		
	}
	
	public void removeVerification(String email)
	{
		verifiedEmails.remove(email.trim().toLowerCase());
	}
	
	
}






