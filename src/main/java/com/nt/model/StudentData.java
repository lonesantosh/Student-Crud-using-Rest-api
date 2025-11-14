package com.nt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class StudentData {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer sId;
	private String name;
	private Long mobNo;
	private String city;
}
