package com.plantTracker.plantTracker.repository;

import com.plantTracker.plantTracker.model.PiantaEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PiantaRepository extends JpaRepository<PiantaEntity, Long> {

	List<PiantaEntity> findAllByUtenti_Id(Long utenteId);
}
