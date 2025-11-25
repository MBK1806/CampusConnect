package com.aub.campusconnect.entity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "event_registration",
    uniqueConstraints = @UniqueConstraint(columnNames = {"event_id", "student_id"})
)//to impose a unique registration constraint without duplicates

public class EventRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Event is required")
    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false) //mark it as required
    private Event event;

    @NotNull(message = "Student is required.")
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false) //mark it as required
    private User student;

    @NotNull(message = "Registration time is required.")
    @FutureOrPresent(message = "Event registration date cannot be in the past")
    @Column(name = "registration_time", nullable = false)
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

