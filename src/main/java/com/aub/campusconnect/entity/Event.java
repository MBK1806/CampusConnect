package com.aub.campusconnect.entity;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Positive;
import com.fasterxml.jackson.annotation.JsonIgnore; 

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;


@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Title is required")
    @Size(max = 255, message = "Title must be at most 255 characters")
    @Column(nullable = false, length = 255)
    private String title;

    @Size(max = 2000, message = "Description must be at most 2000 characters")
    @Column(length = 2000)
    private String description;

    @NotNull(message = "Date and time are required")
    @FutureOrPresent(message = "Event date cannot be in the past")
    @Column(nullable = false)
    private LocalDateTime dateTime;

    @NotNull(message = "Location is required")
    @Column(nullable = false)
    private String location;
    
    @NotNull
    @Positive(message = "Capacity must be greater than 0")
    @Column(nullable = false)
    private int maxParticipants;

    @NotNull(message = "Club is required")
    @ManyToOne
    @JoinColumn(name = "club_id", nullable = false)
    private Club club;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<EventRegistration> registrations;
    
    //helper functions for Event Registration Service
    @Transient  // meaning that it's not stored in DB
    public int getCurrentParticipants() {
        return registrations != null ? registrations.size() : 0;
    }
    
    @Transient  
    public boolean isFull() {
        return getCurrentParticipants() >= maxParticipants;
    }

    public Event() {}

    public Event(String title, String description, LocalDateTime dateTime,
                 String location, int maxParticipants, Club club) {
        this.title = title;
        this.description = description;
        this.dateTime = dateTime;
        this.location = location;
        this.maxParticipants = maxParticipants;
        this.club = club;
    }

    // Getters and setters
    public Long getId() {
    	return id;
    	}

    public void setId(Long id) {
    	this.id = id;
    	}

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

    public Club getClub() {
    	return club;
    	}

    public void setClub(Club club) {
    	this.club = club;
    	}

    public List<EventRegistration> getRegistrations() {
    	return registrations;
    	}

    public void setRegistrations(List<EventRegistration> registrations) {
        this.registrations = registrations;
    }
}
