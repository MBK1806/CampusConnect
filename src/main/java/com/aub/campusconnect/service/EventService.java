package com.aub.campusconnect.service;

import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.entity.Event;
import com.aub.campusconnect.repository.ClubRepository;
import com.aub.campusconnect.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class EventService {
    private final EventRepository eventRepo;
    private final ClubRepository clubRepo;

    public EventService(EventRepository eventRepo, ClubRepository clubRepo) {
        this.eventRepo = eventRepo;
        this.clubRepo = clubRepo;
    }

    public Event createEvent(Long clubId, Event event) {
        Club club = clubRepo.findById(clubId)
                .orElseThrow(() -> new ResourceNotFoundException("Club not found with id " + clubId));
        event.setClub(club);
        return eventRepo.save(event);
    }

    public Event updateEvent(Long eventId, Event updated) {
        Event existing = getById(eventId);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDateTime(updated.getDateTime());
        existing.setLocation(updated.getLocation());
        existing.setMaxParticipants(updated.getMaxParticipants());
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
