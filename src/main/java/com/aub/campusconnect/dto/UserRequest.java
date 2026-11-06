package com.aub.campusconnect.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequest {

	@NotBlank(message= "Username is required.")
	private String username;
	
	@NotBlank(message= "Password is required.")
	@Size(min = 8, max = 255, message = "Password must be at least 8 characters.")
	private String password;
	
    @NotBlank(message = "Email is required.")
    @Email(message = "Please provide a valid email address.")
    private String email;
    
    public UserRequest() {}
    
    public String getUsername() {
    	return username;
    	}

    public void setUsername(String username) {
    	this.username = username;
    	}

    public String getPassword() {
    	return password;
    	}

    public void setPassword(String password) {
    	this.password = password;
    	}

    public String getEmail() {
    	return email;
    	}

    public void setEmail(String email) {
    	this.email = email;
    	}

}
