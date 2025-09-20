package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Model.DemoRequest;
import com.example.demo.Repository.DemoRequestRepository;
@Service
public class DemoRequestServices {

	@Autowired
	private DemoRequestRepository repo;
	
	public DemoRequest createRequest(DemoRequest request) {
		request.setStatus("PENDING");
		return repo.save(request);
	}
	public List<DemoRequest> getRequestByStudent(Long studentId){
		return repo.findBystudentId(studentId);
	}
	public List<DemoRequest> getRequestByTutor(Long tutorId){
		return repo.findBystudentId(tutorId);
	}
	public DemoRequest updateStatus(Long id, String status) {
		DemoRequest req = repo.findById(id).orElse(null);
		if(req != null) {
			req.setStatus(status);
			return repo.save(req);
		}
		return null;
	}
}
