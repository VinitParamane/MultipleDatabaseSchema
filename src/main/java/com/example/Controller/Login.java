package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Repo.identity.UserRepo;
import com.example.Model.identity.*;

@RestController@CrossOrigin
@RequestMapping("/Login")
public class Login {
	
	@Autowired
	UserRepo userrepo;
	
	@RequestMapping("/login")
	public int login(@RequestBody String [] credentials)
	{
		// 1 -> successfull login
		// 0 -> correct username password wrong
		// -1 -> no username 
		// -2 -> something wrong 
		// -3 -> error at server
		try
		{
			//credentials index->0->Username
			////credentials index->1->Password
			String username=credentials[0];
			String password=credentials[1];
			System.out.println(username);
			System.out.println(password);
			int count=userrepo.countByUsername(username);
			System.out.println(count);
			if(count==1)
			{
				Users user=userrepo.findByUsername(username);
				if(password.equals(user.getPassword()))
				{
					System.out.println(true);
					return 1;
				}
				else
				{
					return 0;
				}
			}
			else if(count==0)
			{
				return -1;
			}
			else
			{
				return -2;
				
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return -3;
		}
		
	}
}
