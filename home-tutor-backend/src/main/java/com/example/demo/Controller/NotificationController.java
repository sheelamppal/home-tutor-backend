package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Notification;
import com.example.demo.Services.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	
	@Autowired
	private NotificationService service;
	
	@PostMapping("/create")
	public Notification create(@RequestParam Long userId, @RequestParam String message) {
		return service.createNotification(userId, message);
	}
   @GetMapping("/user/{userId}")
   public List<Notification> getUserNotification(@PathVariable Long userId){
	   return service.getNotifications(userId);
   }
   
   @PutMapping("/{id}/read")
   public Notification markAsRead(@PathVariable Long id) {
	   return service.markAsRead(id);
   }
}
