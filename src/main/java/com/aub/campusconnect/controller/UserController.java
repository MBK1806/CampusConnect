package com.aub.campusconnect.controller;

import java.util.List;
import com.aub.campusconnect.service.UserService;
import com.aub.campusconnect.entity.User;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/users")
public class UserController {
	
	private final UserService service;
	
	public UserController(UserService service) {
		this.service=service;
	}
	
	@GetMapping
	public List<User> getAll(){
		return service.findAll();
	}
	
	@PostMapping
	public User create(@RequestBody User user) {
		return service.save(user);
	}
	
	@PutMapping
	public User modify(@RequestBody User user) {
		
	}
	
	
	
	
}
