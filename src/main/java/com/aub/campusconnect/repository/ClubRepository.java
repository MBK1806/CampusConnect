package com.aub.campusconnect.repository;

import com.aub.campusconnect.entity.Club;
import com.aub.campusconnect.entity.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClubRepository extends JpaRepository<Club,Long>{
	//SpringBoot automatically writes the code for the functions you write here
	//findByName -> searches name field
	//Containing -> equivalent to "contains keywo{rd" - Uses SQL LIKE '%keyword%'
	//IgnoreCase -> ignores capital and lower case mismatches - case insensitive
	List<Club> findByNameContainingIgnoreCase(String name);
	
	List<Club> findByManager(User manager);
}
