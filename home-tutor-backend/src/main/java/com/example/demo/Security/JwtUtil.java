package com.example.demo.Security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;


@Component
public class JwtUtil {
 private final Key key;
 private final long expirationMs;
 
 public JwtUtil(@Value("${jwt.secret}") String secret,
      @Value("${jwt.expiration-ms}") long expirationMs) {
    	  this.key = Keys.hmacShaKeyFor(secret.getBytes());
    	  this.expirationMs = expirationMs;
      }
 //gernate token
      public String generateToken(String username) {
    	  Date now = new Date();
    	  Date exp = new Date(now.getTime() + expirationMs);
    	  
    	  return Jwts.builder()
    			  .setSubject(username)
    			  .setIssuedAt(now)
    			  .setExpiration(exp)
    			  .signWith(key,SignatureAlgorithm.HS256)
    			  .compact();
      }
      //extract Username
      public String extractUsername(String token) {
    	  try {
    		  return Jwts.parserBuilder().setSigningKey(key).build()
    				  .parseClaimsJws(token).getBody().getSubject();
    	  }catch(JwtException e) {
    		  return null;
    	  }
      }
      //validate token with username
      public boolean validateToken(String token , String username) {
    	  try {
    		  String extractedUsername = extractUsername(token);
    		  return(extractedUsername != null && extractedUsername.equals(username) && !isTokenExpired(token));
    	  }catch (JwtException e) {
    		  return false;
    	  }
      }
      private boolean isTokenExpired(String token) {
    	  Date expiration = Jwts.parserBuilder().setSigningKey(key)
    			  .build()
    			  .parseClaimsJws(token).getBody().getExpiration();
    	  return expiration.before(new Date());
      }
}
