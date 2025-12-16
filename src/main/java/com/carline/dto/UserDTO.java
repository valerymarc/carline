package com.carline.dto;

import com.carline.enums.UserRole;

import lombok.Data;

@Data
public class UserDTO{

	private Long id;
	private String nom;
	private String email;
	private UserRole userRole;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public UserRole getUtilisateurRole() {
		return userRole;
	}
	public void setUtilisateurRole(UserRole userRole) {
		this.userRole = userRole;
	}
	
	
	
}
