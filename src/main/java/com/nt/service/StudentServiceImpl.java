package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.model.StudentData;
import com.nt.repo.IStudentRepo;

@Component
public class StudentServiceImpl implements IStudentService{

	@Autowired
	private IStudentRepo repo;
	
	@Override
	public String addStudent(StudentData st) {
	int id=repo.save(st).getSId();
		return "Student is saved with id "+id;
	}
	
	@Override
	public String addGroupOfStudent(List<StudentData> list) {
		Iterable<StudentData> obj=repo.saveAll(list);
		return "Student are saved "+obj;
	}
	
	@Override
	public StudentData getStudentById(int id) {
		
		return  repo.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));
	}
	@Override
	public Iterable<StudentData> findStudentByIds(List<Integer> ids) {
		
		return repo.findAllById(ids);
	}
	
	@Override
	public Iterable<StudentData> getAllRecords() {
		
		return repo.findAll();
	}
	@Override
	public long count() {
	
		return repo.count();
	}
	
	@Override
	public boolean isExist(int id) {
		
		return repo.existsById(id);
	}
	
	@Override
	public String updateMobileNo(int id, long newMobNo) {
		Optional<StudentData> op=repo.findById(id);
		if(op.isPresent()) {
			StudentData update=op.get();
			update.setMobNo(newMobNo);;
			repo.save(update);
			return id+ " record mobile no is updated";
		}else {
		return id+" is not present in DB";
		}
	}
	
	@Override
	public String removeStudent(int id) {
	Optional<StudentData> op1=repo.findById(id);
	if(op1.isPresent()) {
		repo.deleteById(id);
		return id+" record is deleted";
	}else {
		return id+" records is not present";
	}
	}
	
	@Override
	public String removeAll() {
		long count=repo.count();
		repo.deleteAll();
		return count+" records are deleted";
	}
	
}
