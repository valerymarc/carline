package com.carline.dto;

import com.carline.enums.StatutOffre;

public class OffreDTO {

	private Long id;
	
	private double prix;
	
	private StatutOffre statutOffre;
	
	private Long UserId;
	
	private Long voitureId;
	
	private String username;
	
	private String nomVoiture;
	
	private String marqueVoiture;
	
	private String email;
	
	private String nomVendeur;
	
	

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

	public StatutOffre getStatutOffre() {
		return statutOffre;
	}

	public void setStatutOffre(StatutOffre statutOffre) {
		this.statutOffre = statutOffre;
	}

	public Long getUserId() {
		return UserId;
	}

	public void setUserId(Long userId) {
		UserId = userId;
	}

	public Long getVoitureId() {
		return voitureId;
	}

	public void setVoitureId(Long voitureId) {
		this.voitureId = voitureId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getNomVoiture() {
		return nomVoiture;
	}

	public void setNomVoiture(String nomVoiture) {
		this.nomVoiture = nomVoiture;
	}

	public String getMarqueVoiture() {
		return marqueVoiture;
	}

	public void setMarqueVoiture(String marqueVoiture) {
		this.marqueVoiture = marqueVoiture;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNomVendeur() {
		return nomVendeur;
	}

	public void setNomVendeur(String nomVendeur) {
		this.nomVendeur = nomVendeur;
	}
	
	
	
	
	
}
