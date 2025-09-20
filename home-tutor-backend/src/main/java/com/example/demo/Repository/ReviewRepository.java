package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
 List<Review> findByTutorId(Long tutorId);
 List<Review> findByStudentId(Long studentId);
}
