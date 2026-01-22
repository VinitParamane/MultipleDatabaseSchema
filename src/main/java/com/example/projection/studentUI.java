package com.example.projection;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Model.identity.Users;

public interface studentUI extends JpaRepository<Users, Integer> {
	
	int getId();
	String getusername();

}
