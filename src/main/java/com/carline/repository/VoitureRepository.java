package com.carline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.carline.entity.Voiture;

@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {

	
	@Query("SELECT v FROM Voiture v WHERE " +
		       "(:marque IS NULL OR LOWER(v.marque) LIKE LOWER(CONCAT('%', :marque, '%'))) AND " +
		       "(:type IS NULL OR LOWER(v.type) LIKE LOWER(CONCAT('%', :type, '%'))) AND " +
		       "(:couleur IS NULL OR LOWER(v.couleur) LIKE LOWER(CONCAT('%', :couleur, '%'))) AND " +
		       "(:transmission IS NULL OR LOWER(v.transmission) LIKE LOWER(CONCAT('%', :transmission, '%')))")
		List<Voiture> searchVoitures(@Param("marque") String marque,
		                              @Param("type") String type,
		                              @Param("couleur") String couleur,
		                              @Param("transmission") String transmission);
	
	
	
	    List<Voiture> findAllByUserId(Long userId);
	    
	    
	    Long countByUserId(Long userId);
	    
	    Long countByUserIdAndEstVenduTrue(Long userId);

}


      
