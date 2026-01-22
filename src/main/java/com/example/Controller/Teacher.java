package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Repo.academic.AssignmentRepo;
import com.example.Repo.academic.ExamsRepo;
import com.example.Repo.identity.UserRepo;
import com.example.projection.studentUI;
import com.example.Model.academic.*;

import java.util.*;

@CrossOrigin@RestController
@RequestMapping("/Teacher")
public class Teacher {
	
	@Autowired
	UserRepo userrepo;
	@Autowired
	ExamsRepo examsrepo;
	@Autowired
	AssignmentRepo assignmentrepo;
	
	
	@RequestMapping("/updateAssignmentand{assignment}and{id}")
	public int updateMarks(@PathVariable String assignment,@PathVariable int id)
	{
		//1->save properly
		//2->error on server
		try
		{

            Assignment task=new Assignment();
			task.setStatus(0);
			task.setTask(assignment);
			assignmentrepo.save(task);
			
			Relation relation=new Relation();
			relation.setStudent_id(id);
			relation.setTask_id(assignmentrepo.getIdByTask(assignment));
			
			return 1;
			
			
		}
		catch(Exception e)
		{
			
			e.printStackTrace();
			return 0;
			}
	}
	
	
	@RequestMapping("/updateMarksand{mark}and{id}")
	public int updateMarks(@PathVariable int mark,@PathVariable int id)
	{
		//1->save properly
		//2->error on server
		try
		{
			Exams exam=new Exams();
			exam.setMarks(mark);
			exam.setStudentid(id);
			examsrepo.save(exam);
			return 1;
			
			
		}
		catch(Exception e)
		{
			
			e.printStackTrace();
			return 0;
			}
	}
	
	@RequestMapping("/getStudentForAssignment")
	public List<studentUI> getStudentForAssignment()
	{
		//null ->exception at server
		try {
		return userrepo.getStudentsForAssignment();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	@RequestMapping("/getStudentForMarks")
	public List<studentUI> getStudentForMarks()
	{
		//null ->exception at server
		try {
		return userrepo.getStudentsForMarks();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	
}
   