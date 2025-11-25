package com.aub.campusconnect.service;

import java.util.List;
import java.time.LocalDateTime;

import com.aub.campusconnect.entity.EventRegistration;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.entity.Event;
import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.repository.EventRegistrationRepository;
import com.aub.campusconnect.repository.EventRepository;
import com.aub.campusconnect.repository.UserRepository;
import com.aub.campusconnect.exception.UnauthorizedException;
import org.springframework.stereotype.Service;

@Service
public class EventRegistrationService {
	private final EventRegistrationRepository eventRegRepo;
	private final EventRepository eventRepo;
	private final UserRepository userRepo;
	
	public EventRegistrationService(EventRegistrationRepository eventRegRepo, EventRepository eventRepo, UserRepository userRepo) {
		this.eventRegRepo=eventRegRepo;
		this.eventRepo=eventRepo;
		this.userRepo=userRepo;
	}
	
	public List<EventRegistration> getAll(){
		return eventRegRepo.findAll();
	}
	
	public List<EventRegistration> getAllEventRegistrations(Long eventId){
		Event event=eventRepo.findById(eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found."));
		return eventRegRepo.getByEventId(eventId);
	}
	
	public List<EventRegistration> getRegisteredByStudent(Long studentId){
		User student= userRepo.findById(studentId)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found."));
		return eventRegRepo.findByStudent(student);
	}
	
	public void registerForEvent(Long studentId, Long eventId) {
		User student= userRepo.findById(studentId)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found."));
		Event event=eventRepo.findById(eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found."));
		if (eventRegRepo.countByEventId(eventId)>=event.getMaxParticipants()) {
			throw new IllegalStateException("Event is full!");
		}
		if (eventRegRepo.existsByEventIdAndStudentId(eventId,studentId)) {
			throw new IllegalStateException("Already registered for event.");
		}
		if (!student.isActive()) {
			throw new UnauthorizedException("Deactivated users cannot sign up for events.");
		}
		EventRegistration registration=new EventRegistration(event, student);
		eventRegRepo.save(registration);

		//  Send notifications
        notificationService.sendEventRegistrationConfirmation(student, event);
        if (event.getClub() != null && event.getClub().getManager() != null) {
            notificationService.notifyManagerNewRegistration(
                    event.getClub().getManager(),
                    student,
                    event
            );
        }

	}
	
	public void cancelRegistration(Long studentId, Long eventId) {
		User student= userRepo.findById(studentId)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found."));
		Event event=eventRepo.findById(eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found."));
		if (!eventRegRepo.existsByEventIdAndStudentId(eventId,studentId)) {
			throw new IllegalStateException("Already not in event.");
		}
		if(!event.getDateTime().isAfter(LocalDateTime.now())) {
			EventRegistration registration=eventRegRepo.findByEventIdAndStudentId(eventId,studentId)
					.orElseThrow(() -> new ResourceNotFoundException("Registration not found."));
			eventRegRepo.delete(registration);
		}
		else {
			throw new IllegalStateException("Cannot cancel registration after event has started.");
		}
		// Send cancellation confirmation to student
        notificationService.sendEventCancellationConfirmation(student, event);
    }
	}
	
}
