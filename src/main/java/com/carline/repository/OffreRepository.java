package com.carline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carline.entity.Offre;

public interface OffreRepository extends JpaRepository<Offre, Long>{

	List<Offre> findAllByUserId(Long userId);
	
	List<Offre> findAllByVoitureId(Long userId);
}
