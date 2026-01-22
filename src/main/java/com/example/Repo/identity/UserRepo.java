package com.example.Repo.identity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.*;

import com.example.Model.identity.Users;
import com.example.projection.studentUI;


public interface UserRepo extends JpaRepository<Users, Integer> {
	
	int countByUsername(String username);
	Users findByUsername(String username);

	@Query(value="SELECT username FROM identity.user\r\n"
			+ "where identity.user.accountType=2 and id not in (SELECT studentid FROM academic.exams)",nativeQuery = true)
	List<studentUI> getStudentsForMarks();
	
	@Query(value="SELECT username FROM identity.user\r\n"
			+ "where identity.user.accountType=2 and id not in (SELECT student_id FROM academic.relation)",nativeQuery = true)
	List<studentUI> getStudentsForAssignment();
}
