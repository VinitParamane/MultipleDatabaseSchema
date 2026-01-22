package com.example.Repo.academic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.Model.academic.Assignment;

public interface AssignmentRepo extends JpaRepository<Assignment, Integer>{
	
	@Query(value="SELECT id FROM academic.assignment\r\n"
			+ "where task=?1;",nativeQuery = true)
	int getIdByTask(String task);
	


}
