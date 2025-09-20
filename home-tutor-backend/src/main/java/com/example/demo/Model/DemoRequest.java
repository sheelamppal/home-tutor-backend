package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DemoRequest {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long studentId;
	    private Long tutorId;

	    private String subject;
	    private String status; // PENDING, ACCEPTED, REJECTED

	    // --- Getters & Setters ---
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public Long getStudentId() { return studentId; }
	    public void setStudentId(Long studentId) { this.studentId = studentId; }

	    public Long getTutorId() { return tutorId; }
	    public void setTutorId(Long tutorId) { this.tutorId = tutorId; }

	    public String getSubject() { return subject; }
	    public void setSubject(String subject) { this.subject = subject; }

	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }
	}


