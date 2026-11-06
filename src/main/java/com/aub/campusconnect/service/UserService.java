package com.aub.campusconnect.service;

import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.exception.UnauthorizedException;
import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User login(String username, String password) {
        return userRepo.findByUsernameAndPassword(username, password)
                .filter(User::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid credentials or user inactive"));
    }
    
    public long getActiveStudentsCount(Long userId) {
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		if (user.getRole()!=Role.ADMIN) {
			throw new UnauthorizedException("Students may not view these statistics.");
		}
		else {
			return userRepo.countByActiveTrueAndRole(Role.STUDENT);
		}
	}

    public User getById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    public User save(User user) {
        return userRepo.save(user);
    }
    
    public List<User> getAllUsersForAdmin(Long adminId) {
        User admin = getById(adminId);
        if (admin.getRole() != Role.ADMIN) {
        	throw new UnauthorizedException("Access denied: only admins can view all users");
        }
        return userRepo.findAll();
    }

    public User deactivate(Long adminId, Long userId) {
        User admin = getById(adminId);
        if (admin.getRole() != Role.ADMIN) {
        	throw new UnauthorizedException("Access denied: only admins can deactivate users");
        }
        if (adminId.equals(userId)) {
            throw new IllegalStateException("You cannot deactivate your own account.");
        }
        User user = getById(userId);
        user.setActive(false);
        return userRepo.save(user);
    }
}
