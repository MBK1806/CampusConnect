package com.aub.campusconnect.repository;

import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsernameAndPassword(String username, String password);

    List<User> findByRole(Role role);
    
    long countByActiveTrueAndRole(Role role);
}
