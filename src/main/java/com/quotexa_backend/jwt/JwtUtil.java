package com.quotexa_backend.jwt;

import java.nio.charset.StandardCharsets;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private static final String SECRET=
			"quotexa_super_secret_jwt_key_2026_secure_123456789";
	
	private static final long EXPIRATION=24*60*60*1000;
	
	private final SecretKey key=Keys.hmacShaKeyFor(
			SECRET.getBytes(StandardCharsets.UTF_8));
	
	 // ==========================
    // Generate JWT Token
    // ==========================

	public String generateToken(String email) {
		return Jwts.builder()
				.subject(email)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+EXPIRATION))
				.signWith(key)
				.compact();
	}
    
	 // ==========================
    // Extract Username (Email)
    // ==========================
	
	public String extractUsername(String token)
		{
			
		return getClaims(token).getSubject();
		}
	
	// ==========================
    // Validate Token
    // ==========================
	
	public boolean isTokenValid(String token)
	{
		try {
			Claims claims=getClaims(token);
			
			return claims.getExpiration().after(new Date());
			
		}catch(Exception e) {
			return false;
		}
	}
	 // ==========================
    // Read Claims
    // ==========================
	
	private Claims getClaims(String token)
	{
						return Jwts.parser()
								.verifyWith(key)
								.build()
								.parseSignedClaims(token)
								.getPayload();
	}
	

}




