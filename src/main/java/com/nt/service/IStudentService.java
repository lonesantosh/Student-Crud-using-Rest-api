package com.nt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nt.model.StudentData;

@Service
public interface IStudentService {

	
	public String addStudent(StudentData st);
	public String addGroupOfStudent(List<StudentData> list);
	
	public StudentData getStudentById(int id);
	public Iterable<StudentData> findStudentByIds(List<Integer> ids);
	public Iterable<StudentData> getAllRecords();
	public long count();
	public boolean isExist(int id);
	
	public String updateMobileNo(int id,long newMobNo);
	public String removeStudent(int id);
	
	public String removeAll();
}
