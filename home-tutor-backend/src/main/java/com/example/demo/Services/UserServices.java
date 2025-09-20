package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;

@Service
public class UserServices {

	@Autowired
	private UserRepository repo;
	 public User register(User user) {
		 return repo.save(user);
	 }
	 public User login(String username, String password) {
	        return repo.findByUsername(username)
	        .filter(u -> u.getPassword().equals(password)).orElse(null);
	          
}
}
