package com.example.demo.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Security.CustomUserDetailsService;
import com.example.demo.Security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	 @Autowired
	    private CustomUserDetailsService userDetailsService;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody User user){
		if(userRepo.findByUsername(user.getUsername()).isPresent()) {
			return ResponseEntity.badRequest().body(Map.of("error", "Username already taken"));
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		if(user.getRole() == null) user.setRole("ROLE_STUDENT");
		User saved = userRepo.save(user);
		return ResponseEntity.ok(saved);
	}
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String, String> body){
		String username = body.get("username");
		String password = body.get("password");
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
			
		}catch(BadCredentialsException ex) {
			return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
		}
		UserDetails userDetails = userDetailsService.loadUserByUsername(username);
		String token = jwtUtil.generateToken(username);
		return ResponseEntity.ok(Map.of("token",token));
	}

}
