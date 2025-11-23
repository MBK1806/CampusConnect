package com.aub.campusconnect.service;

import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.repository.ClubRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ClubService {
	private final ClubRepository clubRepo;
	
	public ClubService(ClubRepository clubRepo) {
		this.clubRepo=clubRepo;
	}
	
	
	
	
}
