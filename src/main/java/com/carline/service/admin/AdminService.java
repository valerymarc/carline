package com.carline.service.admin;

import java.util.List;

import com.carline.dto.OffreDTO;
import com.carline.dto.SearchVoitureDTO;
import com.carline.dto.VoitureDTO;

public interface AdminService {

	List<VoitureDTO> getAllVoitures();

	VoitureDTO getVoitureById(Long id);
	
	void deleteVoiture(Long id);
	
	List<VoitureDTO> searchVoiture(SearchVoitureDTO searchVoitureDto);
	
	List<OffreDTO> getOffres();
	
	boolean changerStatutOffre(Long offreId, String statut);
}
