package com.aub.campusconnect.controller;

import com.aub.campusconnect.dto.UserRequest;
import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PatchMapping;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;
	
	public UserController(UserService userService) {
        this.userService = userService;
    }
	
    //Register a new user
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@Valid @RequestBody UserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setRole(Role.STUDENT); //default
        user.setActive(true);

        User saved = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    //no @Valid here because it already checked during registration. 
    //DB already makes sure stored users are valid.
    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest loginRequest) {
        User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    //Get all users
    @GetMapping
    public List<User> getAllUsers(@RequestParam Long adminId) {
        return userService.getAllUsersForAdmin(adminId);
    }
    
    @GetMapping("/count")
    public Long getTotalClubCount(@RequestParam Long userId) {
        return userService.getActiveStudentsCount(userId);
    }

    //Get single user by id
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getById(id);
    }

    //Deactivate user
    @PatchMapping("/{id}/deactivate")
    public User deactivateUser(@RequestParam Long adminId, @PathVariable Long id) {
        return userService.deactivate(adminId, id);
    }

    public static class LoginRequest {
        private String username;
        private String password;

        public LoginRequest() {}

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
    }
}
