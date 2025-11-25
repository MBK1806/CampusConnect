package com.aub.campusconnect.service;

import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.exception.UnauthorizedException;
import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.entity.Event;
import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.dto.EventRequest; 
import com.aub.campusconnect.repository.ClubRepository;
import com.aub.campusconnect.repository.EventRepository;
import com.aub.campusconnect.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class EventService {
    private final EventRepository eventRepo;
    private final ClubRepository clubRepo;
    private final UserRepository userRepo;

    public EventService(EventRepository eventRepo, ClubRepository clubRepo, UserRepository userRepo) {
        this.eventRepo = eventRepo;
        this.clubRepo = clubRepo;
        this.userRepo=userRepo;
    }
    
    public long getTotalEventCount(Long userId) {
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		if (user.getRole()!=Role.ADMIN) {
			throw new UnauthorizedException("Students may not view these statistics.");
		}
		else {
			return eventRepo.count();
		}
	}

    public Event createEvent(EventRequest request) {
        Club club = clubRepo.findById(request.getClubId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Club not found with id " + request.getClubId()));

        Event event = new Event();
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setDateTime(request.getDateTime());
        event.setLocation(request.getLocation());
        event.setMaxParticipants(request.getMaxParticipants());
        event.setClub(club);

        return eventRepo.save(event);
    }

    public Event updateEvent(Long eventId, EventRequest request) {
        Event existing = getById(eventId);
        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setDateTime(request.getDateTime());
        existing.setLocation(request.getLocation());
        existing.setMaxParticipants(request.getMaxParticipants());
        return eventRepo.save(existing);
    }

    public void deleteEvent(Long eventId) {
        if (!eventRepo.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found with id " + eventId);
        }
        eventRepo.deleteById(eventId);
    }

    public Event getById(Long id) {
        return eventRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + id));
    }

    public List<Event> findUpcoming(Long clubId, LocalDate date, String keyword) {
        LocalDateTime from = (date != null) ? date.atStartOfDay() : LocalDateTime.now();
        List<Event> events = eventRepo.findByDateTimeAfter(from);

        if (clubId != null) {
            Club club = clubRepo.findById(clubId)
                    .orElseThrow(() -> new ResourceNotFoundException("Club not found with id " + clubId));
            events.removeIf(e -> !e.getClub().getId().equals(club.getId()));
        }

        if (keyword != null && !keyword.isBlank()) {
            String lower = keyword.toLowerCase();
            events.removeIf(e ->
                    (e.getTitle() == null || !e.getTitle().toLowerCase().contains(lower)) &&
                    (e.getDescription() == null || !e.getDescription().toLowerCase().contains(lower))
            );
        }

        return events;
    }
}
