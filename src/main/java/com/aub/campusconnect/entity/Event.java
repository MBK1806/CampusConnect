package com.aub.campusconnect.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDateTime dateTime;

    private String location;

    private int maxParticipants;

    @ManyToOne
    @JoinColumn(name = "club_id")
    private Club club;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EventRegistration> registrations;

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
