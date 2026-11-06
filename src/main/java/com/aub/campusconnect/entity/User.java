package com.aub.campusconnect.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonIgnore; 

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    //generates auto_incrementing ID (1,2,3,...)
    private Long id;

    @NotBlank(message= "Username is required.")
    @Column(nullable = false, unique = true) 
    //makes sure DB doesn't contain NULL in that column
    //also two users cannot have the same username
    private String username;

    @NotBlank(message= "Password is required.")
    @Size(min = 8, max = 255, message = "Password must be at least 8 characters.")
    @Column(nullable = false) 
    @JsonIgnore
    //makes sure DB doesn't contain NULL in that column
    private String password;

    @NotBlank(message = "Email is required.")
    @Email(message = "Please provide a valid email address.")
    @Column(nullable = false, unique = true)
    //makes sure DB doesn't contain NULL in that column
    //also two users cannot have the same email
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean active = true;

    // Constructors
    public User() {} //first one has to be empty

    public User(String username, String password, String email, Role role) {
        this.username = username;
        this.password = password;
        this.email = email;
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

    public String getEmail() {
    	return email;
    	}

    public void setEmail(String email) {
    	this.email = email;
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
