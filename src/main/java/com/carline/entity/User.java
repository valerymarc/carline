package com.carline.entity;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.carline.dto.UserDTO;
import com.carline.enums.UserRole;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User implements UserDetails{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nom;
	
	private String email;
	
	private String password;
	
	@Enumerated(EnumType.STRING)
	private UserRole userRole;
	
	public User() {
		
	}
	
	public UserDTO getUtilisateurDTO() {
		UserDTO userDTO = new UserDTO();
		userDTO.setId(id);
		userDTO.setNom(nom);
		userDTO.setEmail(email);
		userDTO.setUtilisateurRole(userRole);
		return userDTO;
	}
	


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



	public UserRole getUserRole() {
		return userRole;
	}
	
	 public void setUserRole(UserRole userRole) {
			this.userRole = userRole;
		}



	public void setPassword(String password) {
		this.password = password;
	}



	@Override
	    public Collection<? extends GrantedAuthority> getAuthorities() {
	        // Exemple : retourne [ROLE_ADMIN] ou [ROLE_USER]
	        return List.of(new SimpleGrantedAuthority("ROLE_"+this.userRole.name()));
	    }
	 
	 @Override
	    public String getUsername() {
	        return this.email;
	    }
	 
	 @Override
	    public String getPassword() {
		 return this.password;
	 }
	 
	 @Override
	    public boolean isAccountNonExpired() {
	        return true;
	    }
	 
	 @Override
	    public boolean isAccountNonLocked() {
	        return true;
	    }
	 
	 @Override
	    public boolean isCredentialsNonExpired() {
	        return true;
	    }
	 
	 @Override
	    public boolean isEnabled() {
	        return true;
	    }
}
