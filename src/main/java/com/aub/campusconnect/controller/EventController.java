package com.aub.campusconnect.controller;

import java.time.LocalDate;
import java.util.List;
import jakarta.validation.Valid;

import com.aub.campusconnect.entity.Event;
import com.aub.campusconnect.service.EventService;
import com.aub.campusconnect.dto.EventRequest;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/events")
@CrossOrigin
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // View upcoming events with filters: by club, by date, by keyword
    @GetMapping
    public List<Event> getEvents(
            @RequestParam(required = false) Long clubId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(required = false) String keyword
    ) {
        return eventService.findUpcoming(clubId, date, keyword);
    }
    
    @GetMapping("/count")
    public Long getTotalClubCount(@RequestParam Long userId) {
        return eventService.getTotalEventCount(userId);
    }

    @GetMapping("/{id}")
    public Event getEvent(@PathVariable Long id) {
        return eventService.getById(id);
    }

 // Create event – called by club manager
    @PostMapping
    public Event createEvent(@RequestParam Long managerId,
                             @Valid @RequestBody EventRequest eventRequest) {
        return eventService.createEvent(managerId, eventRequest);
    }

    // Update event
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id,
                             @RequestParam Long managerId,
                             @Valid @RequestBody EventRequest eventRequest) {
        return eventService.updateEvent(id, managerId, eventRequest);
    }

    // Delete event (Admin or manager of the club)
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id,
                            @RequestParam Long userId) {
        eventService.deleteEvent(id, userId);
    }
}
