package com.aub.campusconnect.service;

import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.entity.Role;
import com.aub.campusconnect.entity.User;
import com.aub.campusconnect.exception.ResourceNotFoundException;
import com.aub.campusconnect.exception.UnauthorizedException;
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
	
	public long getTotalClubCount(Long userId) {
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		if (user.getRole()!=Role.ADMIN) {
			throw new UnauthorizedException("Students may not view these statistics.");
		}
		else {
			return clubRepo.count();
		}
	}
	
	public Club getById(Long id) {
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
		if (manager.getRole()!=Role.MANAGER || !manager.isActive()) {//if it's not a manager or manager is not active
			throw new UnauthorizedException("Only active club managers can create clubs.");
		}
		Club club=new Club(name, description, manager);
		return clubRepo.save(club);
	}
	
	public Club updateClub(Long clubId, String name, String description, Long userId) {
		//check if club exists in DB
		Club club=getById(clubId);
		//check if manager is in DB
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		//check if user is not the club's manager and isn't an admin -> they're a student, throw an exception
		if (!club.getManager().getId().equals(userId) && user.getRole()!=Role.ADMIN){
			throw new UnauthorizedException("Not authorized to modify this club.");
		}
		if (!user.isActive()) {
			throw new UnauthorizedException("Deactivated users cannot modify clubs.");
		}
		club.setName(name);
		club.setDescription(description);
		return clubRepo.save(club);
	}
	
	public void deleteClub(Long clubId, Long userId) {
		//check if club exists in DB
		Club club=getById(clubId);
		//check if manager is in DB
		User user=userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found."));
		//check if user is not the club's manager and isn't an admin -> they're a student, throw an exception
		if (!club.getManager().getId().equals(userId) && user.getRole()!=Role.ADMIN){
			throw new UnauthorizedException("Not authorized to delete this club.");
		}
		if (!user.isActive()) {
			throw new UnauthorizedException("Deactivated users cannot delete clubs.");
		}
		clubRepo.delete(club);
	}
	
	
	
	
	
	
	
}
