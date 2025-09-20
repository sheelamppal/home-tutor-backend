package com.example.demo.Config;	


	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.context.annotation.Bean;
	import org.springframework.context.annotation.Configuration;
	import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
	import org.springframework.security.crypto.password.PasswordEncoder;
	import org.springframework.security.web.SecurityFilterChain;
	import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.Security.CustomUserDetailsService;
import com.example.demo.Security.JwtAuthenticationFilter;

import jakarta.servlet.Filter;

	@Configuration
	@EnableMethodSecurity
	public class SecurityConfig {
		
		@Autowired
		private JwtAuthenticationFilter jwtFilter;
		
		@Autowired
		private CustomUserDetailsService userDetailsService;
		@Bean
		public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
			
			  // System.out.println("🚀 Loading Security Filter Chain..."); // DEBUG
		return	http
			.csrf(csrf -> csrf.disable())
			.cors(cors -> {})
			.authorizeHttpRequests(auth -> auth
					.requestMatchers(                   
							"/api/auth/**",             // Auth (register, login)
		                    "/api/user/register",
		                    "/api/user/login",
		                    "/api/students/register",
		                    "/api/students/all",
		                    "/api/students/city",
		                    "/api/students/search/city/**",
		                    "/api/students/search/subject/**",
		                    "/api/tutors/register",
		                    "/api/tutors/all",
		                    "/api/tutors/search/city/**",
		                    "/api/tutors/search/subject/**",
                            "/api/message/**",
		                    "/api/plans/all",
		                    "/api/plans/**",
		                    "/api/demo-requests/**" ,
		                    "/api/notifications/**",
		                    "/api/reviews/add",
		                    "/api/reviews/**",
		                    "/api/payments/**",
		                    "/api/admin/**"
		                    
).permitAll()
					.anyRequest().authenticated()
					)
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).build();
			}

		// ✅ CORS configuration bean
	    @Bean
	    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
	        org.springframework.web.cors.CorsConfiguration configuration = new org.springframework.web.cors.CorsConfiguration();
	        configuration.addAllowedOriginPattern("*"); // allow all origins
	        configuration.addAllowedMethod("*"); // allow all HTTP methods
	        configuration.addAllowedHeader("*"); // allow all headers
	        configuration.setAllowCredentials(true);

	        org.springframework.web.cors.UrlBasedCorsConfigurationSource source = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();
	        source.registerCorsConfiguration("/**", configuration);
	        return source;
	    }
		@Bean
		public PasswordEncoder passwordEncoder() {
			return new BCryptPasswordEncoder();
		}
		@Bean
		public DaoAuthenticationProvider authenticationProvider() {
			DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
			authProvider.setUserDetailsService(userDetailsService);
			authProvider.setPasswordEncoder(passwordEncoder());
			return authProvider;
		}
		
		@Bean
		public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
			return config.getAuthenticationManager();
		}
	}


