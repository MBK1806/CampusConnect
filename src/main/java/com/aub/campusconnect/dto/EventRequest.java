package com.aub.campusconnect.dto;
import java.time.LocalDateTime;

//DTO - Data Transfer Object
import jakarta.validation.constraints.NotBlank;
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
    
    @NotNull(message = "Capacity is required")
    @Positive(message = "Capacity must be greater than 0")
    private int maxParticipants;
    
    @NotNull(message = "Club is required")
    private Club club;
}
