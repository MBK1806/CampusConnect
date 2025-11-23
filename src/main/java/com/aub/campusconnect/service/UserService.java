package com.aub.campusconnect.service;

import com.aub.campusconnect.exception.ResourceNotFoundException;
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

    public List<User> findAll() {
        return userRepo.findAll();
    }

    public User getById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    public User save(User user) {
        return userRepo.save(user);
    }
    
    public User updateUsername(Long id, String newName) {
    	User user=getById(id);
    	user.setUsername(newName);
    	return userRepo.save(user);
    }

    public User deactivate(Long id) {
        User u = getById(id);
        u.setActive(false);
        return userRepo.save(u);
    }
}