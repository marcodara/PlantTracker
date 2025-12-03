package com.plantTracker.plantTracker.repository;

import com.plantTracker.plantTracker.model.SpeciePiantaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpeciePiantaRepository extends JpaRepository<SpeciePiantaEntity, Long> {
	
}
