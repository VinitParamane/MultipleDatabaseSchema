package com.example.Model.identity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity@Getter@Setter@ToString@NoArgsConstructor@AllArgsConstructor
@Table(name="user")
public class Users {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	int id;
	String username;
	String password;
	int accountType;//1->Teacher 2->Student

}
