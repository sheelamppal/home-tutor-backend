package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Student;
import com.example.demo.Services.StudentServices;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	@Autowired
 private StudentServices service;
	
	@PostMapping("/register")
	public Student registerStudent(@RequestBody Student student) {
		return service.registerStudent(student);
	}
 
	@GetMapping("/all")
	public List<Student> getAllStudents(){
		return service.getAllStudents();
		}
	@GetMapping("/search/city/{city}")
	public List<Student> searchByCity(@PathVariable String city){
		return service.searchByCity(city);
		}
	 @GetMapping("/search/subject/{subject}")
	 public List<Student> searchBySubject(@PathVariable String subject){
		 return service.searchBySubject(subject);
	 }
}
