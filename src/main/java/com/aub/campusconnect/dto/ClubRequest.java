package com.aub.campusconnect.dto;
//DTO - Data Transfer Object
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClubRequest {
    
    @NotBlank(message = "Club name is required")
    private String name;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    @NotNull(message = "Manager ID is required")
    private Long managerId;
    
    public ClubRequest() {}
    
    public String getName() { 
    	return name; 
    	}
    
    public void setName(String name) { 
    	this.name = name; 
    	}
    
    public String getDescription() { 
    	return description;
    	}
    
    public void setDescription(String description) { 
    	this.description = description;
    	}
    
    public Long getManagerId() { 
    	return managerId; 
    	}
    
    public void setManagerId(Long managerId) { 
    	this.managerId = managerId;
    	}
}