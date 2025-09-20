package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.DemoRequest;
import com.example.demo.Services.DemoRequestServices;

@RestController
@RequestMapping("/api/demo-requests")
public class DemoRequestController {
	
	@Autowired
	private DemoRequestServices service;

	@PostMapping("/create")
	public DemoRequest createRequest(@RequestBody DemoRequest request) {
		return service.createRequest(request);
	}
	@GetMapping("/student/{studentId}")
	public  List<DemoRequest> getstudentRequests(@PathVariable Long studentId){
		return service.getRequestByStudent(studentId);
	}

	@GetMapping("/tutor/{tutorId}")
	public  List<DemoRequest> gettutorRequests(@PathVariable Long tutorId){
		return service.getRequestByTutor(tutorId);
	}
	 @PutMapping("/{id}/status")
	    public DemoRequest updateStatus(@PathVariable Long id, @RequestParam String status) {
	        return service.updateStatus(id, status);
	    }
}
