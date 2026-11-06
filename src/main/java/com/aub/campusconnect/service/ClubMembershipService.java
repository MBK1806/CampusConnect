package com.aub.campusconnect.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.entity.ClubMembership;
import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.exception.UnauthorizedException;
import com.aub.campusconnect.repository.ClubMembershipRepository;
import com.aub.campusconnect.repository.ClubRepository;
import com.aub.campusconnect.repository.UserRepository;

@Service
public class ClubMembershipService {
    private final ClubMembershipRepository membershipRepo;
    private final ClubRepository clubRepo;
    private final UserRepository userRepo;

    public ClubMembershipService(ClubMembershipRepository membershipRepo,
                                 ClubRepository clubRepo,
                                 UserRepository userRepo) {
        this.membershipRepo = membershipRepo;
        this.clubRepo = clubRepo;
        this.userRepo = userRepo;
    }

    public List<ClubMembership> getMembershipsByStudent(Long studentId) {
        User student = userRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));
        return membershipRepo.findByStudent(student);
    }

    public void joinClub(Long studentId, Long clubId) {
        User student = userRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));
        Club club = clubRepo.findById(clubId)
                .orElseThrow(() -> new ResourceNotFoundException("Club not found."));

        if (student.getRole() != Role.STUDENT) {
            throw new UnauthorizedException("Only students can join clubs.");
        }
        if (!student.isActive()) {
            throw new UnauthorizedException("Deactivated users cannot join clubs.");
        }
        if (membershipRepo.existsByClubIdAndStudentId(clubId, studentId)) {
            throw new IllegalStateException("You are already a member of this club.");
        }
        membershipRepo.save(new ClubMembership(club, student));
    }

    public void leaveClub(Long studentId, Long clubId) {
        ClubMembership membership = membershipRepo.findByClubIdAndStudentId(clubId, studentId)
                .orElseThrow(() -> new ResourceNotFoundException("You are not a member of this club."));
        membershipRepo.delete(membership);
    }
}
