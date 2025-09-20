package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Payment;
import com.example.demo.Model.Review;
import com.example.demo.Model.Student;
import com.example.demo.Model.Tutor;
import com.example.demo.Model.User;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Repository.ReviewRepository;
import com.example.demo.Repository.StudentRepository;
import com.example.demo.Repository.TutorRepository;
import com.example.demo.Repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
	
	@Autowired private UserRepository userRepo;
	@Autowired private TutorRepository tutorRepo;
   @Autowired private StudentRepository studentRepo;
   @Autowired private PaymentRepository paymentRepo;
   @Autowired private ReviewRepository reviewRepo;
   
   @GetMapping("/users")
   public List<User> getAllUsers(){
	   return userRepo.findAll();
   }
   @GetMapping("/tutors")
   public List<Tutor> getAllTutors(){
	   return tutorRepo.findAll();
   }
   @GetMapping("/students")
   public List<Student> getAllStudents() {
       return studentRepo.findAll();
   }

   // --- Get All Payments ---
   @GetMapping("/payments")
   public List<Payment> getAllPayments() {
       return paymentRepo.findAll();
   }

   // --- Get All Reviews ---
   @GetMapping("/reviews")
   public List<Review> getAllReviews() {
       return reviewRepo.findAll();
   }

   // --- Delete User (Admin Power) ---
   @DeleteMapping("/users/{id}")
   public String deleteUser(@PathVariable Long id) {
       userRepo.deleteById(id);
       return "User with ID " + id + " deleted successfully";
   }
}
