package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.Notification;

public interface NotificationRepository  extends JpaRepository<Notification, Long>{
	List<Notification> findByUserId(Long userId);

}
