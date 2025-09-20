package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {
	List<Student> findByCity(String city);
	List<Student> findBySubjectContainingIgnoreCase(String subject);

	
}
