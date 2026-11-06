package com.aub.campusconnect.repository;

import com.aub.campusconnect.entity.Event;

import com.aub.campusconnect.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;





import java.util.List;
import java.time.LocalDateTime;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByClub(Club club);

    List<Event> findByDateTimeAfter(LocalDateTime dateTime);

    List<Event> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String titleKeyword, String descKeyword
    );
}