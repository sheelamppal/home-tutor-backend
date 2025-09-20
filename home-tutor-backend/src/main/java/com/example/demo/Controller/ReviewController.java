package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Review;
import com.example.demo.Services.ReviewServices;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
	
	@Autowired
	private ReviewServices service;
	
	@PostMapping("/add")
	public Review addReview(@RequestBody Review review) {
		return service.addReview(review);
	}
	@GetMapping("/tutor/{tutorId}")
	public List<Review> getTutorReviews(@PathVariable Long tutorId){
		return service.getReviewForTutor(tutorId);
	}
	@GetMapping("/student/{studentId}")
	public List<Review> getStudentReviews(@PathVariable Long studentId){
		return service.getReviewByStudent(studentId);
	}

}
