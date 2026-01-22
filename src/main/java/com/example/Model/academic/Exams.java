package com.example.Model.academic;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter@Setter@AllArgsConstructor@NoArgsConstructor@Entity@ToString
@Table(name="exams")
public class Exams {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	int studentid;
	int marks;

}
