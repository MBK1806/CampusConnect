package com.aub.campusconnect.controller;

import java.util.List;

import com.aub.campusconnect.entity.EventRegistration;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.service.EventRegistrationService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/eventRegistration")
public class EventRegistrationController {
	private final EventRegistrationService service;
	
	public EventRegistrationController(EventRegistrationService service) {
		this.service = service;
	}
	
	// Get all event registrations
	@GetMapping
	public List<EventRegistration> getAllRegistrations() {
		return service.getAll();
	}
	
	// Get all registrations for a specific event (for club managers)
	@GetMapping("/event/{eventId}")
	public List<User> getEventRegistrations(@PathVariable Long eventId, @RequestParam Long managerId) {
		return service.getEventParticipants(eventId, managerId);
	}
	
	// Get all events a student is registered for
	@GetMapping("/student/{studentId}")
	public List<EventRegistration> getStudentRegistrations(@PathVariable Long studentId) {
		return service.getRegisteredByStudent(studentId);
	}
	
	// Register a student for an event
	@PostMapping
	public void registerForEvent(@RequestParam Long studentId, @RequestParam Long eventId) {
		service.registerForEvent(studentId, eventId);
	}
	
	// Cancel a student's registration for an event
	@DeleteMapping
	public void cancelRegistration(@RequestParam Long studentId, @RequestParam Long eventId) {
		service.cancelRegistration(studentId, eventId);
	}
}

