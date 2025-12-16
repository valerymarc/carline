package com.carline.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carline.dto.OffreDTO;
import com.carline.dto.SearchVoitureDTO;
import com.carline.dto.VoitureDTO;
import com.carline.service.admin.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

	private final AdminService adminService;
	
    public AdminController(AdminService adminService) {
    	this.adminService = adminService;
    }
	
	@GetMapping("/voitures")
	public ResponseEntity<List<VoitureDTO>> getAllVoitures(){
		return ResponseEntity.ok(adminService.getAllVoitures());
	}
	
	@GetMapping("/voiture/{id}")
	public ResponseEntity<VoitureDTO> getVoitureById(@PathVariable Long id){
		return ResponseEntity.ok(adminService.getVoitureById(id));
	}
	
	@DeleteMapping("/voiture/{id}")
	public ResponseEntity<Void> deleteVoiture(@PathVariable Long id){
		adminService.deleteVoiture(id);
		return ResponseEntity.ok(null);
	}
	
	@PostMapping("/voiture/search")
	public ResponseEntity<List<VoitureDTO>> searchVoiture(@RequestBody SearchVoitureDTO searchVoitureDTO){
		return ResponseEntity.ok(adminService.searchVoiture(searchVoitureDTO));
	}
	
	@GetMapping("/voiture/offres")
	public ResponseEntity<List<OffreDTO>> getOffres(){
		return ResponseEntity.ok(adminService.getOffres());
	}
	
	
	@GetMapping("/voiture/offre/{offreId}/{statut}")
	public ResponseEntity<Void> changerStatutOffre(@PathVariable Long offreId, @PathVariable String statut){
		boolean success =  adminService.changerStatutOffre(offreId, statut);
		if(success) return ResponseEntity.ok(null);
		return ResponseEntity.notFound().build();
	}
}
