package com.aub.campusconnect.dto;
//DTO - Data Transfer Object
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ClubRequest {
    
    @NotBlank(message = "Club name is required")
    @Size(max=60, message="Title must be at most 60 characters")
    private String name;
    
    @NotBlank(message = "Description is required")
    @Size(max=400, message="Title must be at most 60 characters")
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