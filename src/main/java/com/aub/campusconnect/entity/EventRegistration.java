package com.aub.campusconnect.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "event_registration",
    uniqueConstraints = @UniqueConstraint(columnNames = {"event_id", "student_id"}) //specific columns contain unique values
)

public class EventRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    private LocalDateTime registrationTime;

    public EventRegistration() {}

    public EventRegistration(Event event, User student) {
        this.event = event;
        this.student = student;
        this.registrationTime = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() {
    	return id;
    	}

    public void setId(Long id) {
    	this.id = id;
    	}

    public Event getEvent() {
    	return event;
    	}

    public void setEvent(Event event) {
    	this.event = event;
    	}

    public User getStudent() {
    	return student;
    	}

    public void setStudent(User student) {
    	this.student = student;
    	}

    public LocalDateTime getRegistrationTime() {
    	return registrationTime;
    	}

    public void setRegistrationTime(LocalDateTime registrationTime) {
        this.registrationTime = registrationTime;
    }
}


