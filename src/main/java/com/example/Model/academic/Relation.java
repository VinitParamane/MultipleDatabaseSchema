package com.example.Model.academic;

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

@Getter@Setter@AllArgsConstructor@NoArgsConstructor@Entity@ToString
@Table(name="relation")
public class Relation {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	int student_id;
	int task_id;
}
