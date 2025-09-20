package com.example.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Notification;
import com.example.demo.Repository.NotificationRepository;

@Service
public class NotificationService {

	@Autowired
	private NotificationRepository repo;
	
	public Notification createNotification(Long userId, String message) {
		Notification notification = new Notification();
		notification.setUserId(userId);
		notification.setMessage(message);
		return repo.save(notification);
	}
	public List<Notification> getNotifications(Long userId){
		return repo.findByUserId(userId);
	}
	public Notification markAsRead(Long id) {
		Notification notif = repo.findById(id).orElse(null);
		if(notif != null) {
			notif.setRead(true);
			return repo.save(notif);
		}
		return null;
	}
}
