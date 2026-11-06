package com.aub.campusconnect.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aub.campusconnect.entity.ClubMembership;
import com.aub.campusconnect.service.ClubMembershipService;

@RestController
@RequestMapping("/api/clubMembership")
public class ClubMembershipController {
    private final ClubMembershipService service;

    public ClubMembershipController(ClubMembershipService service) {
        this.service = service;
    }

    // All clubs a student has joined
    @GetMapping("/student/{studentId}")
    public List<ClubMembership> getStudentMemberships(@PathVariable Long studentId) {
        return service.getMembershipsByStudent(studentId);
    }

    // Join a club
    @PostMapping
    public void joinClub(@RequestParam Long studentId, @RequestParam Long clubId) {
        service.joinClub(studentId, clubId);
    }

    // Leave a club
    @DeleteMapping
    public void leaveClub(@RequestParam Long studentId, @RequestParam Long clubId) {
        service.leaveClub(studentId, clubId);
    }
}
