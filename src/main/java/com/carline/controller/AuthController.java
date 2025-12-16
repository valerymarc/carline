package com.carline.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carline.dto.AuthenticationRequest;
import com.carline.dto.AuthenticationResponse;
import com.carline.dto.SignupRequest;
import com.carline.dto.UserDTO;
import com.carline.entity.User;
import com.carline.repository.UserRepository;
import com.carline.service.auth.AuthService;
import com.carline.service.jwt.UserService;
import com.carline.utils.JWTUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

	private final AuthService authService;
	
	private final JWTUtil jwtUtil;
	
	private final UserService userService;
	
	private final UserRepository userRepository;
	
	private final AuthenticationManager authenticationManager;
	
	public AuthController(AuthService authService, JWTUtil jwtUtil, UserService userService, UserRepository userRepository, AuthenticationManager authenticationManager) {
		this.authService = authService;
		this.jwtUtil = jwtUtil;
		this.userService = userService;
		this.userRepository = userRepository;
		this.authenticationManager = authenticationManager;
	}
	
	@PostMapping("/inscription")
	public ResponseEntity<?> signup(@RequestBody SignupRequest signupRequest){
		if(authService.hasUserWithEmail(signupRequest.getEmail())) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("Cet utilisateur existe déjà !");
		}
		
		UserDTO userDTO = authService.signup(signupRequest);
		if(userDTO == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(userDTO);
	}
	
	
	@PostMapping("/login")
	public AuthenticationResponse login(@RequestBody AuthenticationRequest authenticationRequest) {
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(), authenticationRequest.getPassword()));
			
		}catch(BadCredentialsException e) {
			throw new BadCredentialsException("Nom d'utilisateur ou mot de passe incorrect ! ");
		}
		
		final UserDetails userDetails = userService.userDetailsService().loadUserByUsername(authenticationRequest.getEmail());
		Optional<User> optionUser = userRepository.findFirstByEmail(authenticationRequest.getEmail());
		final String jwt = jwtUtil.generateToken(userDetails);
		AuthenticationResponse response = new AuthenticationResponse();
		if(optionUser.isPresent()) {
			response.setJwt(jwt);
			response.setUserRole(optionUser.get().getUserRole());
			response.setUserId(optionUser.get().getId());
		}
		return response;
		
	}
}
