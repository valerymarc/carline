package com.carline.entity;

import java.time.OffsetTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.carline.dto.OffreDTO;
import com.carline.enums.StatutOffre;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Offre {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private double prix;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private User user;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "voiture_id", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JsonIgnore
	private Voiture voiture;
	
	private StatutOffre statutOffre;

	public Offre() {}
	
	
	public OffreDTO getOffreDto() {
		OffreDTO dto = new OffreDTO();
		dto.setId(id);
		dto.setPrix(prix);
		dto.setVoitureId(voiture.getId());
		dto.setNomVoiture(voiture.getNom());
		dto.setMarqueVoiture(voiture.getMarque());
		dto.setStatutOffre(statutOffre);
		dto.setEmail(user.getEmail());
		dto.setUsername(user.getNom());
		dto.setNomVendeur(voiture.getUser().getNom());
		return dto;
	}
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Voiture getVoiture() {
		return voiture;
	}

	public void setVoiture(Voiture voiture) {
		this.voiture = voiture;
	}

	public StatutOffre getStatutOffre() {
		return statutOffre;
	}

	public void setStatutOffre(StatutOffre statutOffre) {
		this.statutOffre = statutOffre;
	}
	
	
}
