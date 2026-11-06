package com.aub.campusconnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aub.campusconnect.entity.ClubMembership;
import com.aub.campusconnect.entity.User;

public interface ClubMembershipRepository extends JpaRepository<ClubMembership, Long> {
    List<ClubMembership> findByStudent(User student);

    boolean existsByClubIdAndStudentId(Long clubId, Long studentId);

    Optional<ClubMembership> findByClubIdAndStudentId(Long clubId, Long studentId);
}
