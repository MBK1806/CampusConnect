package com.aub.campusconnect.dto;
import java.time.LocalDateTime;

//DTO - Data Transfer Object
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Positive;

public class EventRequest {
	
    @NotNull(message = "Title is required")
    @Size(max = 255, message = "Title must be at most 255 characters")
    private String title;
    
    @Size(max = 2000, message = "Description must be at most 2000 characters")
    private String description;
    
    @NotNull(message = "Date and time are required")
    @FutureOrPresent(message = "Event date/time cannot be in the past")
    private LocalDateTime dateTime;
    
    @NotNull(message = "Location is required")
    private String location;
    
    @Positive(message = "Capacity must be greater than 0")
    private int maxParticipants;
    
    @NotNull(message = "Club is required")
    private Long clubId;
    
    @NotNull(message = "Manager ID is required")
    private Long managerId;
    
    public EventRequest() {}
    
    
    public String getTitle() {
    	return title;
    	}

    public void setTitle(String title) {
    	this.title = title;
    	}

    public String getDescription() {
    	return description;
    	}

    public void setDescription(String description) {
    	this.description = description;
    	}

    public LocalDateTime getDateTime() {
    	return dateTime;
    	}

    public void setDateTime(LocalDateTime dateTime) {
    	this.dateTime = dateTime;
    	}

    public String getLocation() {
    	return location;
    	}

    public void setLocation(String location) {
    	this.location = location;
    	}

    public int getMaxParticipants() {
    	return maxParticipants;
    	}

    public void setMaxParticipants(int maxParticipants) {
    	this.maxParticipants = maxParticipants;
    	}

    public Long getClubId() { 
    	return clubId; 
    	}
    
    public void setClubId(Long clubId) { 
    	this.clubId = clubId; 
    	}
    
    public Long getManagerId() { 
    	return managerId; 
    	}
    
    public void setManagerId(Long managerId) { 
    	this.managerId = managerId;
    	}
}