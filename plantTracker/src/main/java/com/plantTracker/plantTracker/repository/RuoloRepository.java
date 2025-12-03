package com.plantTracker.plantTracker.repository;

import com.plantTracker.plantTracker.model.RuoloEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RuoloRepository extends JpaRepository<RuoloEntity, Long> {
    Optional<RuoloEntity> findByNome(String nome);
}
