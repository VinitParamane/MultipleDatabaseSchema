package com.example.Repo.academic;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Model.academic.Assignment;
import com.example.Model.academic.Exams;

public interface ExamsRepo extends JpaRepository<Exams, Integer>{

}
