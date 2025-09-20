package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Tutor;
import com.example.demo.Repository.TutorRepository;

@Service
public class TutorServices {
	
	@Autowired
	private TutorRepository repo;
	
	public Tutor registerTutor(Tutor  tutor) {
		return repo.save(tutor);
	}
  public List<Tutor> getAllTutors(){
	  return repo.findAll();
  }
  public List<Tutor> searchTutorByCity(String city){
	  return repo.findByCity(city);
  }
  public List<Tutor> searchTutorBySubject(String subject){
	  return repo.findBySubjectContainingIgnoreCase(subject);
}
}
