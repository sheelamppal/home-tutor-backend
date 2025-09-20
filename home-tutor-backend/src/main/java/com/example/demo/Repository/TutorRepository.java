package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.Tutor;

public interface TutorRepository extends JpaRepository<Tutor, Long> {
    List<Tutor> findByCity(String city);
    List<Tutor> findBySubjectContainingIgnoreCase(String subject);

}
