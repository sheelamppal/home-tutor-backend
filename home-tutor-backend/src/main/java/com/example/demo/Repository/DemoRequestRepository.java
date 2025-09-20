package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.DemoRequest;


public interface DemoRequestRepository extends JpaRepository<DemoRequest,Long> {
	List<DemoRequest> findBystudentId(Long studentId);
	List<DemoRequest> findByTutorId(Long tutoeId);
 

}
