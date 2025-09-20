package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Student;
import com.example.demo.Repository.StudentRepository;

@Service
public class StudentServices {

	@Autowired
private StudentRepository repo;
 public Student registerStudent(Student student) {
	 return repo.save(student);
 }
 public List<Student> getAllStudents(){
	 return repo.findAll();
	 }
 public List<Student> searchByCity(String city){
	 return repo.findByCity(city);
 }
 public List<Student> searchBySubject(String subject){
	 return repo.findBySubjectContainingIgnoreCase(subject);
 }
}
