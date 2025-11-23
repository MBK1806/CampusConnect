package com.aub.campusconnect.service;

import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.repository.ClubRepository;
import com.aub.campusconnect.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ClubService {
	private final ClubRepository clubRepo;
	private final UserRepository userRepo;
	
	public ClubService(ClubRepository clubRepo, UserRepository userRepo) {
		this.clubRepo=clubRepo;
		this.userRepo=userRepo;
	}
	
	public List<Club> getAllClubs(){
		return clubRepo.findAll();
	}
	
	public Club findById(Long id) {
		return clubRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Club not found."));
	}
	
	public List<Club> searchByName(String name) {
		return clubRepo.findByNameContainingIgnoreCase(name);
	}
	
	public List<Club> getClubsByManager(Long managerId){
		User manager=userRepo.findById(managerId)
				.orElseThrow(() -> new ResourceNotFoundException("Manager not found."));
		return clubRepo.findByManager(manager);
	}
	
	public Club createClub(String name, String description, Long managerId) {
		//check if manager is in DB
		User manager=userRepo.findById(managerId)
				.orElseThrow(() -> new ResourceNotFoundException("Manager not found."));
		//check if that "manager" is actually a manager that can create clubs and not just a student
		if (manager.getRole()!=Role.MANAGER) {
			throw new RuntimeException("Only club managers can create clubs.");
		}
		Club club=new Club(name, description, manager);
		return clubRepo.save(club);
	}
	
	public Club updateClub(Long clubId, String name, String description, Long userId) {
		//check if club exists in DB
		Club club=findById(clubId);
		//check if manager is in DB
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		//check if user is not the club's manager and isn't an admin -> they're a student, throw an exception
		if (!club.getManager().getId().equals(userId) && user.getRole()!=Role.ADMIN){
			throw new RuntimeException("Not authorized to modify this club.");
		}
		club.setName(name);
		club.setDescription(description);
		return clubRepo.save(club);
	}
	
	public void deleteClub(Long clubId, String name, String description, Long userId) {
		//check if club exists in DB
		Club club=findById(clubId);
		//check if manager is in DB
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		//check if user is not the club's manager and isn't an admin -> they're a student, throw an exception
		if (!club.getManager().getId().equals(userId) && user.getRole()!=Role.ADMIN){
			throw new RuntimeException("Not authorized to delete this club.");
		}
		clubRepo.delete(club);
	}
	
	
	
	
	
	
	
}
