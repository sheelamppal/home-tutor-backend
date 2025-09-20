package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Tutor;
import com.example.demo.Services.TutorServices;

@RestController
@RequestMapping("/api/tutors")
public class TutorController {

	@Autowired
	private TutorServices service;
	
	@PostMapping("/register")
	public Tutor registerTutor(@RequestBody Tutor tutor) {
		return service.registerTutor(tutor);
	}
	
	@GetMapping("/all")
	public List<Tutor> getAllTutors(){
		return service.getAllTutors();	
		}
	@GetMapping("/search/city/{city}")
	public List<Tutor> searchByCity(@PathVariable String city){
		return service.searchTutorByCity(city);
	}
	
	@GetMapping("/search/subject/{subject}")
	public List<Tutor> searchBySubject(@PathVariable String subject){
		return service.searchTutorBySubject(subject);
	}
}
