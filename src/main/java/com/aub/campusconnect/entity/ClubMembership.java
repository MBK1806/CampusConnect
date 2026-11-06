package com.aub.campusconnect.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(
    name = "club_membership",
    uniqueConstraints = @UniqueConstraint(columnNames = {"club_id", "student_id"})
) // a student can join a club only once
public class ClubMembership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Club is required.")
    @ManyToOne
    @JoinColumn(name = "club_id", nullable = false)
    private Club club;

    @NotNull(message = "Student is required.")
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private User student;

    @NotNull(message = "Join time is required.")
    @Column(name = "joined_at", nullable = false)
    private LocalDateTime joinedAt;

    public ClubMembership() {}

    public ClubMembership(Club club, User student) {
        this.club = club;
        this.student = student;
        this.joinedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Club getClub() {
        return club;
    }

    public void setClub(Club club) {
        this.club = club;
    }

    public User getStudent() {
        return student;
    }

    public void setStudent(User student) {
        this.student = student;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }
}
