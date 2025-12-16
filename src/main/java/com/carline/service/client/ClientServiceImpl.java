package com.carline.service.client;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import com.carline.dto.AnalyticsDTO;
import com.carline.dto.OffreDTO;
import com.carline.dto.SearchVoitureDTO;
import com.carline.dto.VoitureDTO;
import com.carline.entity.Offre;
import com.carline.entity.User;
import com.carline.entity.Voiture;
import com.carline.enums.StatutOffre;
import com.carline.repository.OffreRepository;
import com.carline.repository.UserRepository;
import com.carline.repository.VoitureRepository;

@Service
public class ClientServiceImpl implements ClientService{

	private final UserRepository userRepository;
	private final VoitureRepository voitureRepository;
	private final OffreRepository offreRepository;
	
	public ClientServiceImpl(UserRepository userRepository, VoitureRepository voitureRepository, OffreRepository offreRepository) {
		this.userRepository = userRepository;
		this.voitureRepository = voitureRepository;
		this.offreRepository = offreRepository;
	}
	
	@Override
	public boolean createVoiture(VoitureDTO dto) throws IOException{
		Optional<User> optionUser = userRepository.findById(dto.getUserId());
		if(optionUser.isPresent()) {
			Voiture voiture = new Voiture();
			voiture.setNom(dto.getNom());
			voiture.setMarque(dto.getMarque());
			voiture.setPrix(dto.getPrix());
			voiture.setDescription(dto.getDescription());
			voiture.setCouleur(dto.getCouleur());
			voiture.setTransmission(dto.getTransmission());
			voiture.setEstVendu(false);
			voiture.setType(dto.getType());
			voiture.setAnnee(dto.getAnnee());
			//voiture.setImg(dto.getImg().getBytes());
			
			 if (dto.getImg() != null) {
		            voiture.setImg(dto.getImg().getBytes());
		        } else {
		            // Par exemple, tu peux définir une image par défaut, ou laisser null
		            voiture.setImg(null);
		        }
			
		    voiture.setUser(optionUser.get());
		    voitureRepository.save(voiture);
		    return true;
		}
		return false;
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
	
	@Override
	public boolean updateVoiture(Long id, VoitureDTO dto) throws IOException{
	    Optional<Voiture> optionVoiture = voitureRepository.findById(id);
	 
	    if(optionVoiture.isPresent()) {
	    	Voiture voiture = optionVoiture.get();
	    	
	    	 // Conserver l'utilisateur déjà associé à la voiture
	        User existingUser = voiture.getUser();
	    	
			voiture.setNom(dto.getNom());
			voiture.setMarque(dto.getMarque());
			voiture.setPrix(dto.getPrix());
			voiture.setDescription(dto.getDescription());
			voiture.setCouleur(dto.getCouleur());
			voiture.setTransmission(dto.getTransmission());
			voiture.setType(dto.getType());
			voiture.setAnnee(dto.getAnnee());
			//voiture.setImg(dto.getImg().getBytes());
			
			 if (dto.getImg() != null) {
		            voiture.setImg(dto.getImg().getBytes());
		        } else {
		            // Par exemple, tu peux définir une image par défaut, ou laisser null
		            voiture.setImg(null);
		        }
			 voiture.setUser(existingUser);
			
	
		    voitureRepository.save(voiture);
		    return true;
	    }
	    return false;
	}
	
	
	/*public List<VoitureDTO> searchVoiture(SearchVoitureDTO searchVoitureDto){
		Voiture voiture = new Voiture();
		voiture.setType(searchVoitureDto.getType());
		voiture.setCouleur(searchVoitureDto.getCouleur());
		voiture.setMarque(searchVoitureDto.getMarque());
		voiture.setTransmission(searchVoitureDto.getTransmission());
		
		ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll() .withIgnoreNullValues()
				.withMatcher("marque", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
				.withMatcher("type", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
				.withMatcher("couleur", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
				.withMatcher("transmission", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
		
		Example<Voiture> voitureExample = Example.of(voiture, exampleMatcher);
		List<Voiture> result = voitureRepository.findAll(voitureExample);
		System.out.println("Résultat simple : " + result);
		return result.stream().map(Voiture::getVoitureDTO).collect(Collectors.toList());
				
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
	public List<VoitureDTO> obtenirMesVoitures(Long userId){
		return voitureRepository.findAllByUserId(userId).stream().map(Voiture::getVoitureDTO).collect(Collectors.toList());
	}
	
	@Override
	public boolean offreVoiture(OffreDTO offreDto) {
		Optional<Voiture> optionVoiture = voitureRepository.findById(offreDto.getVoitureId());
		Optional<User> optionUser = userRepository.findById(offreDto.getUserId());
		
		if(optionVoiture.isPresent() && optionUser.isPresent()) {
			Offre offre = new Offre();
			offre.setUser(optionUser.get());
			offre.setVoiture(optionVoiture.get());
			offre.setPrix(offreDto.getPrix());
			offre.setStatutOffre(StatutOffre.ATTENTE);
			offreRepository.save(offre);
			
			return true;
		}
		
		return false;
	}
	
	@Override
	public List<OffreDTO> getOffreByUserId(Long userId){
		return offreRepository.findAllByUserId(userId).stream().map(Offre::getOffreDto).collect(Collectors.toList());
	}
	
	@Override
	public List<OffreDTO> getOffreByVoitureId(Long voitureId){
		return offreRepository.findAllByVoitureId(voitureId).stream().map(Offre::getOffreDto).collect(Collectors.toList());
	}
	
	@Override
	public boolean changerStatutOffre(Long offreId, String statut) {
		Optional<Offre> optionOffre = offreRepository.findById(offreId);
		if(optionOffre.isPresent()) {
			Offre offreExistante = optionOffre.get();
			Voiture voiture = optionOffre.get().getVoiture();
			if(Objects.equals(statut, "Approuve")){
				offreExistante.setStatutOffre(StatutOffre.APPROUVE);
				voiture.setEstVendu(true);
			}else {
				offreExistante.setStatutOffre(StatutOffre.REJETE);
			}
			offreRepository.save(offreExistante);
			return true;
		}
		return false;
	}
	
	
	@Override
	public AnalyticsDTO getAnalytics(Long userId) {
		AnalyticsDTO analyticsDto = new AnalyticsDTO();
		analyticsDto.setTotalVoitures(voitureRepository.countByUserId(userId));
		analyticsDto.setNbVoitureVendues(voitureRepository.countByUserIdAndEstVenduTrue(userId));
		return analyticsDto;
		
	}

}
