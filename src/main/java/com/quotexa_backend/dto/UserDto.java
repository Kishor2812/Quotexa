package com.quotexa_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserDto {
	
	@NotBlank(message="Full Name is required")
	private String fullName;
	
	@NotBlank(message="Mobile Number is required")
	@Pattern(
			regexp="^[0-9]{10}$",
			message="Mobile Number must be 10 digits"
			)
	private String mobile;
	
	@NotBlank(message="Email is required")
	@Email(message="Invalid Email Format")
	private String email;
	
	@NotBlank(message="Password is required")
	@Size(
			min=6,
			message="Password must be at least 6 charaters"
			)
	private String password;

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	

}
