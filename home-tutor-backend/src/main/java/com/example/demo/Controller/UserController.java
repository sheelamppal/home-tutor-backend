package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Services.UserServices;

@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserServices services;
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return services.register(user);
	}
    // --- Login API ---
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        User u = services.login(user.getEmail(), user.getPassword());
        if (u != null) {
            return ResponseEntity.ok("Login successful!");
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }


}
