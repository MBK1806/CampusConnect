package com.aub.campusconnect.controller;

import java.util.List;
import jakarta.validation.Valid;

import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.service.ClubService;
import com.aub.campusconnect.dto.ClubRequest;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/clubs")// there's /api because /clubs could be the path to a webpage
public class ClubController {
	private final ClubService service;
	
	public ClubController(ClubService service) {
		this.service=service;
	}
	
	@GetMapping
	public List<Club> getAllClubs(){
		return service.getAllClubs();
	}
	
	
	@GetMapping("/{id}")
	public Club get(@PathVariable Long id) {
		return service.getById(id);
	}
	
	@GetMapping("/search")//search for clubs
	public List<Club> searchByName(@RequestParam String name){
		return service.searchByName(name);
	}
	
	@GetMapping("/manager/{managerId}")//request all clubs created by a manager
	public List<Club> getClubsByManager(@PathVariable Long managerId){
		return service.getClubsByManager(managerId);
	}
	
	@GetMapping("/count")
    public Long getTotalClubCount(@RequestParam Long userId) {
        return service.getTotalClubCount(userId);
    }
	
	@PostMapping
	public Club createClub(@Valid @RequestBody ClubRequest request) {//springboot automatically maps json to attributes of request
		return service.createClub(
				request.getName(), 
				request.getDescription(), 
				request.getManagerId()
				);
	}
	
	@PutMapping("/{id}")
	public Club updateClub(@PathVariable Long id, @Valid @RequestBody ClubRequest request) {
		return service.updateClub(
				id,
				request.getName(), 
				request.getDescription(), 
				request.getManagerId()
				);
	}
	
	@DeleteMapping("/{id}")
	public void deleteClub(@PathVariable Long id, @RequestParam Long userId) {
		service.deleteClub(id, userId);
	}
	
}
