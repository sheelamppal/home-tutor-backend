package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Review;
import com.example.demo.Repository.ReviewRepository;

@Service
public class ReviewServices {

	@Autowired
	private ReviewRepository repo;
	
	public Review addReview(Review review) {
		return repo.save(review);
	}
	public List<Review> getReviewForTutor(Long tutorId){
		return repo.findByTutorId(tutorId);
	}
	public List<Review> getReviewByStudent(Long studentId){
		return repo.findByStudentId(studentId);
	}
}
