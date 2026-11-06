package com.aub.campusconnect.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore; 

@Entity
public class Club {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Club name is required.")
    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank(message="Desciption is required.")
    @Column(length = 2000)
    private String description;

    @NotNull(message="Manager is required.")
    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;

    @OneToMany(mappedBy = "club", cascade = CascadeType.ALL, orphanRemoval = true) //child that no longer has a parent is also removed from DB
    @JsonIgnore
    private List<Event> events;

    @OneToMany(mappedBy = "club", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<ClubMembership> memberships;
    
    public Club() {}

    public Club(String name, String description, User manager) {
        this.name = name;
        this.description = description;
        this.manager = manager;
    }

    // Getters and setters
    public Long getId() {
    	return id; 
    	}

    public void setId(Long id) {
    	this.id = id;
    	}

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

    public User getManager() {
    	return manager;
    	}

    public void setManager(User manager) {
    	this.manager = manager;
    	}

    public List<Event> getEvents() {
    	return events;
    	}

    public void setEvents(List<Event> events) {
    	this.events = events;
    	}
}
