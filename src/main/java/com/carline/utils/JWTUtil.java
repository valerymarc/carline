package com.carline.utils;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {
	
  private Key getSigningKey() {
	  String SECRET = "4Zt9+eRTOiN8DvwF8XuzFNgL5PYnU5YxdjU0RP5NBYc95";
	  byte[] keyBytes = Decoders.BASE64.decode(SECRET);
	  return Keys.hmacShaKeyFor(keyBytes);
  }
  
  private Claims extractAllClaims(String token) {
	  return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();
  }
  
  private <T> T extractClaims(String token, Function<Claims, T> claimResolvers){
	 final Claims claims = extractAllClaims(token);
	 return claimResolvers.apply(claims);
  }
  
  public String extractUsername(String token) {
	  return extractClaims(token, Claims::getSubject);
  }
  
  private Date extractExpiration(String token) {
	  return extractClaims(token, Claims::getExpiration);
  }
  
  private boolean isTokenExpired(String token) {
	  return extractExpiration(token).before(new Date());
  }
  
  public boolean isTokenValid(String token, UserDetails userDetails) {
	  final String username = extractUsername(token);
	  return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
  }
  
  private String generateToken(Map<String, Object> extractClaims, UserDetails userDetails) {
	  return Jwts.builder().setClaims(extractClaims).setSubject(userDetails.getUsername())
	  .setIssuedAt(new Date(System.currentTimeMillis()))
	  .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
	  .signWith(getSigningKey(), SignatureAlgorithm.HS256).compact();
  }
  
  /*public String generateToken(UserDetails userDetails) {
	  return generateToken(new HashMap<>(), userDetails);
  }*/
  
  
  public String generateToken(UserDetails userDetails) {
	    Map<String, Object> claims = new HashMap<>();
	    claims.put("authorities", userDetails.getAuthorities().stream()
	        .map(GrantedAuthority::getAuthority)
	        .collect(Collectors.toList()));

	    return generateToken(claims, userDetails);
	}

  
  
}
