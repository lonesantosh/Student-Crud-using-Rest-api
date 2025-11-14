package com.nt.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.StudentData;
import com.nt.service.IStudentService;

@RestController
@RequestMapping("/std")
public class StudentController {

	@Autowired
	private IStudentService service;
	@PostMapping("/add")
	public String saveStudent(@RequestBody StudentData data) {
		String result=service.addStudent(data);
		return result;
	}
	@PostMapping("/group")
	public String addGroupsOfObjects(@RequestBody List<StudentData> data) {
		return service.addGroupOfStudent(data);
	} 
	
	@GetMapping("/get/{id}")
	public StudentData getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}
	
	@GetMapping("/getByids")//localhost:4041/std/getByids?ids=104,105,153
	public Iterable<StudentData> getStudentdsByIds(@RequestParam List<Integer> ids) {
		
		Iterable<StudentData> group=service.findStudentByIds(ids);
		return  group;
	}
	
	@PutMapping("/update/{id}/{mobile}")
	public String updateMobile(@PathVariable int id,@PathVariable long mobile) {
		return service.updateMobileNo(id, mobile);
	}
	
	@GetMapping("/all")
	public Iterable<StudentData> findAll(){
		return service.getAllRecords();
	}
	
	@DeleteMapping("/deleteAll")
	public String deleteAll() {
		return service.removeAll();
	}
	
	@GetMapping("/count")
	public Long totalRecords() {
		return service.count();
	}
	@GetMapping("/isexist/{id}")
		public boolean isPresent(@PathVariable int id) {
		return service.isExist(id);	
		}
	
	@DeleteMapping("/delete/{id}")
	public String deleteStudentById(@PathVariable int id){
		return service.removeStudent(id);
	}
}
