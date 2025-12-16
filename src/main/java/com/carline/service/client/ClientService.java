package com.carline.service.client;

import java.io.IOException;
import java.util.List;

import com.carline.dto.AnalyticsDTO;
import com.carline.dto.OffreDTO;
import com.carline.dto.SearchVoitureDTO;
import com.carline.dto.VoitureDTO;

public interface ClientService {

	boolean createVoiture(VoitureDTO dto) throws IOException;
	
	List<VoitureDTO> getAllVoitures();
	
	VoitureDTO getVoitureById(Long id);
	
	void deleteVoiture(Long id);
	
	boolean updateVoiture(Long id, VoitureDTO dto) throws IOException;
	
	List<VoitureDTO> searchVoiture(SearchVoitureDTO searchVoitureDto);
	
	List<VoitureDTO> obtenirMesVoitures(Long userId);
	
	boolean offreVoiture(OffreDTO offreDto);
	
	List<OffreDTO> getOffreByUserId(Long userId);
	
	List<OffreDTO> getOffreByVoitureId(Long voitureId);
	
	boolean changerStatutOffre(Long offreId, String statut);
	
	AnalyticsDTO getAnalytics(Long userId);
}
