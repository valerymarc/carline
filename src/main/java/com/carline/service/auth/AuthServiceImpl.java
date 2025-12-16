package com.carline.service.auth;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.carline.dto.SignupRequest;
import com.carline.dto.UserDTO;
import com.carline.entity.User;
import com.carline.enums.UserRole;
import com.carline.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Service
public class AuthServiceImpl implements AuthService{
	
	private final UserRepository userRepository;
	
	public AuthServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@PostConstruct
	public void creationCompteAdmin() {
		Optional<User> optionalAdmin = userRepository.findByUserRole(UserRole.ADMIN);
		if(optionalAdmin.isEmpty()) {
			User admin = new User();
			admin.setNom("Admin");
			admin.setEmail("admin@test.com");
			admin.setUserRole(UserRole.ADMIN);
			admin.setPassword(new BCryptPasswordEncoder().encode("admin"));
			userRepository.save(admin);
			System.out.println("Le compte Admin a été crée avec succès !");	
		}else {
			System.out.println("Le compte Admin existe déjà !");
		}
	}
	
	
	@PostConstruct
	public void creationCompteClient() {
		//Optional<User> optionalAdmin = userRepository.findByUserRole(UserRole.CLIENT);
		Optional<User> optionalClient = userRepository.findFirstByEmail("jean@hotmail.com");
		if(optionalClient.isEmpty()) {
			User admin = new User();
			admin.setNom("Jean");
			admin.setEmail("jean@hotmail.com");
			admin.setUserRole(UserRole.CLIENT);
			admin.setPassword(new BCryptPasswordEncoder().encode("Customer1234%"));
			userRepository.save(admin);
			System.out.println("Le compte Client a été crée avec succès !");	
		}else {
			System.out.println("Le compte Client existe déjà !");
		}
	}
	
	
	@PostConstruct
	public void creationCompteClient2() {
		//Optional<User> optionalAdmin = userRepository.findByUserRole(UserRole.CLIENT);
		Optional<User> optionalClient2 = userRepository.findFirstByEmail("marc@hotmail.com");
		if(optionalClient2.isEmpty()) {
			User admin = new User();
			admin.setNom("Marc");
			admin.setEmail("marc@hotmail.com");
			admin.setUserRole(UserRole.CLIENT);
			admin.setPassword(new BCryptPasswordEncoder().encode("Customer2345%"));
			userRepository.save(admin);
			System.out.println("Le compte Client2 a été crée avec succès !");	
		}else {
			System.out.println("Le compte Client2 existe déjà !");
		}
	}
	
	
	@Override
	public Boolean hasUserWithEmail(String email) {
		return userRepository.findFirstByEmail(email).isPresent();
	}
	
	@Override
	public UserDTO signup(SignupRequest signupRequest) {
		User user = new User();
		user.setEmail(signupRequest.getEmail());
		user.setNom(signupRequest.getNom());
		user.setPassword(new BCryptPasswordEncoder().encode(signupRequest.getPassword()));
		user.setUserRole(UserRole.CLIENT);
		return userRepository.save(user).getUtilisateurDTO();
		
	}

}
