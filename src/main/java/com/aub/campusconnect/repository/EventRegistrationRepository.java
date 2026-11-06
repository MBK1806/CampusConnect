package com.aub.campusconnect.repository;

import java.util.List;
import java.util.Optional;

import com.aub.campusconnect.entity.EventRegistration;
import com.aub.campusconnect.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EventRegistrationRepository extends JpaRepository<EventRegistration,Long>{
	public List<EventRegistration> findByStudent(User student);
	public Long countByEventId(Long eventId);
	boolean existsByEventIdAndStudentId(Long eventId, Long studentId);
	Optional<EventRegistration> findByEventIdAndStudentId(Long eventId, Long studentId);
	public List<EventRegistration> findByEventId(Long eventId);
}
