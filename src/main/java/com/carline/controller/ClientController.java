package com.carline.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;


import com.carline.dto.OffreDTO;
import com.carline.dto.SearchVoitureDTO;
import com.carline.dto.VoitureDTO;
import com.carline.service.client.ClientService;

@RestController
@RequestMapping("/api/client")
@CrossOrigin("*")
public class ClientController {

	private final ClientService clientService;
	
	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}
	
	@PostMapping(path = "/voiture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> addVoiture(@ModelAttribute VoitureDTO dto) throws IOException{
		try {
	        boolean succes = clientService.createVoiture(dto);
	        if (succes) return ResponseEntity.status(HttpStatus.CREATED).build();
	        else return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	    } catch (Exception e) {
	        e.printStackTrace(); // Affiche la stacktrace dans la console
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                             .body("Erreur serveur : " + e.getMessage());
	    }
	}
	
	@GetMapping("/voitures")
	public ResponseEntity<List<VoitureDTO>> getAllVoitures(){
		return ResponseEntity.ok(clientService.getAllVoitures());
	}
	
	
	@GetMapping("/voiture/{id}")
	public ResponseEntity<VoitureDTO> getVoitureById(@PathVariable Long id){
		return ResponseEntity.ok(clientService.getVoitureById(id));
	}
	
	@DeleteMapping("/voiture/{id}")
	public ResponseEntity<Void> deleteVoiture(@PathVariable Long id){
		clientService.deleteVoiture(id);
		return ResponseEntity.ok(null);
	}
	
	@PutMapping(path="/voiture/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateVoiture(@PathVariable Long id, @ModelAttribute VoitureDTO dto) throws IOException{
		try {
	        boolean succes = clientService.updateVoiture(id, dto);
	        if (succes) return ResponseEntity.status(HttpStatus.OK).build();
	        else return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	    } catch (IOException e) {
	        e.printStackTrace(); // Affiche la stacktrace dans la console
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                             .body("Erreur serveur : " + e.getMessage());
	    }
	}
	
	@PostMapping("/voiture/search")
	public ResponseEntity<List<VoitureDTO>> searchVoiture(@RequestBody SearchVoitureDTO searchVoitureDTO){
		return ResponseEntity.ok(clientService.searchVoiture(searchVoitureDTO));
	}
	
	@GetMapping("/mesvoitures/{userId}")
	public ResponseEntity<List<VoitureDTO>> getMyVoitures(@PathVariable Long userId){
		return ResponseEntity.ok(clientService.obtenirMesVoitures(userId));
	}
	
	@PostMapping("/voiture/offre")
	public ResponseEntity<?> offreVoiture(@RequestBody OffreDTO dto){
	     boolean succes = clientService.offreVoiture(dto);
	     if (succes) return ResponseEntity.status(HttpStatus.CREATED).build();
	     else return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();   
	}
	
	@GetMapping("/voiture/offre/{userId}")
	public ResponseEntity<List<OffreDTO>> getOffreByUserId(@PathVariable Long userId){
		return ResponseEntity.ok(clientService.getOffreByUserId(userId));
	}
	
	@GetMapping("/voiture/{voitureId}/offres")
	public ResponseEntity<List<OffreDTO>> getOffreByVoitureId(@PathVariable Long voitureId){
		return ResponseEntity.ok(clientService.getOffreByVoitureId(voitureId));
	}
	
	@GetMapping("/voiture/offre/{offreId}/{statut}")
	public ResponseEntity<Void> changerStatutOffre(@PathVariable Long offreId, @PathVariable String statut){
		boolean success =  clientService.changerStatutOffre(offreId, statut);
		if(success) return ResponseEntity.ok(null);
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/voiture/statistique/{userId}")
	public ResponseEntity<?> getStatistiques(@PathVariable Long userId){
		return ResponseEntity.ok(clientService.getAnalytics(userId));
	}
}
