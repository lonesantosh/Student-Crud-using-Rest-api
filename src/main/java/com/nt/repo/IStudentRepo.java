package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.model.StudentData;

public interface IStudentRepo extends JpaRepository<StudentData, Integer> {

}
