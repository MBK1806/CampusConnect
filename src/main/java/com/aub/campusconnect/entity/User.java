package com.aub.campusconnect.entity;

import jakarta.persistence.*;
//import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    //generates auto_incrementing ID (1,2,3,...)
    private Long id;
    
    //@NotBlank(message= "Username is required.") we'll add these if time permits
    @Column(nullable = false, unique = true) 
    //makes sure DB doesn't contain NULL in that column
    //also two users cannot have the same username
    private String username;

    //@NotBlank(message= "Password is required.") we'll add these if time permits
    @Column(nullable = false) //makes sure DB doesn't contain NULL in that column
    private String password;

    private String fullName;

    @Enumerated(EnumType.STRING)
    private Role role;
    
    private boolean active = true;

    // Constructors
    public User() {} //first one has to be empty

    public User(String username, String password, String fullName, Role role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
        this.active = true;
    }

    // Getters and setters
    public Long getId() {
    	return id;
    	}

    public void setId(Long id) {
    	this.id = id;
    	}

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

    public String getFullName() {
    	return fullName;
    	}

    public void setFullName(String fullName) {
    	this.fullName = fullName;
    	}

    public Role getRole() {
    	return role;
    	}

    public void setRole(Role role) {
    	this.role = role;
    	}

    public boolean isActive() {
    	return active;
    	}

    public void setActive(boolean active) {
    	this.active = active;
    	}
}
