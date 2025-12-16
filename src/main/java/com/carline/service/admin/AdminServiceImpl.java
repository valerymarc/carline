package com.carline.service.admin;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.carline.dto.OffreDTO;
import com.carline.dto.SearchVoitureDTO;
import com.carline.dto.VoitureDTO;
import com.carline.entity.Offre;
import com.carline.entity.Voiture;
import com.carline.enums.StatutOffre;
import com.carline.repository.OffreRepository;
import com.carline.repository.VoitureRepository;

@Service
public class AdminServiceImpl implements AdminService{

	private final VoitureRepository voitureRepository;
	private final OffreRepository offreRepository;
	
	public AdminServiceImpl(VoitureRepository voitureRepository, OffreRepository offreRepository) {
		this.voitureRepository = voitureRepository;
		this.offreRepository = offreRepository;
	}
	
	@Override
	public List<VoitureDTO> getAllVoitures(){
		return voitureRepository.findAll().stream().map(Voiture::getVoitureDTO).collect(Collectors.toList());
	}
	
	@Override
	public VoitureDTO getVoitureById(Long id) {
	  Optional<Voiture> optionalVoiture = voitureRepository.findById(id);
	  return optionalVoiture.map(Voiture::getVoitureDTO).orElse(null);
	  
	}
	
	@Override
	public void deleteVoiture(Long id) {
		voitureRepository.deleteById(id);
	}
	
	/*public List<VoitureDTO> searchVoiture(SearchVoitureDTO searchVoitureDto){
		Voiture voiture = new Voiture();
		voiture.setType(searchVoitureDto.getType());
		voiture.setCouleur(searchVoitureDto.getCouleur());
		voiture.setMarque(searchVoitureDto.getMarque());
		voiture.setTransmission(searchVoitureDto.getTransmission());
		ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll()
				.withMatcher("marque", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
				.withMatcher("type", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
				.withMatcher("couleur", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
				.withMatcher("transmission", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
		
		Example<Voiture> voitureExample = Example.of(voiture, exampleMatcher);
		List<Voiture> voitures = voitureRepository.findAll(voitureExample);
		
		return voitures.stream().map(Voiture::getVoitureDTO).collect(Collectors.toList());
				
	}*/
	
	
	@Override
	public List<VoitureDTO> searchVoiture(SearchVoitureDTO dto) {
	    List<Voiture> voitures = voitureRepository.searchVoitures(
	        dto.getMarque(),
	        dto.getType(),
	        dto.getCouleur(),
	        dto.getTransmission()
	    );

	    return voitures.stream().map(Voiture::getVoitureDTO).collect(Collectors.toList());
	}
	
	@Override
	public List<OffreDTO> getOffres(){
		return offreRepository.findAll().stream().map(Offre::getOffreDto).collect(Collectors.toList());
	}
	
	@Override
	public boolean changerStatutOffre(Long offreId, String statut) {
		Optional<Offre> optionOffre = offreRepository.findById(offreId);
		if(optionOffre.isPresent()) {
			Offre offreExistante = optionOffre.get();
			if(Objects.equals(statut, "Approuvé")){
				offreExistante.setStatutOffre(StatutOffre.APPROUVE);
			}else {
				offreExistante.setStatutOffre(StatutOffre.REJETE);
			}
			offreRepository.save(offreExistante);
			return true;
		}
		return false;
	}
}
