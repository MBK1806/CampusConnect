package com.aub.campusconnect.repository;

import com.aub.campusconnect.entity.Event;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long>{}
