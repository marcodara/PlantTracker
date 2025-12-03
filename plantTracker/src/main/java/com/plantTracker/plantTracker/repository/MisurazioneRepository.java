package com.plantTracker.plantTracker.repository;

import com.plantTracker.plantTracker.model.MisurazioneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MisurazioneRepository extends JpaRepository<MisurazioneEntity, Long> {
    
    // Trova tutte le misurazioni per una specifica pianta
    List<MisurazioneEntity> findByPiantaIdOrderByDataMisurazioneDesc(Long piantaId);
    
    // Trova le ultime N misurazioni per una pianta
    List<MisurazioneEntity> findTop10ByPiantaIdOrderByDataMisurazioneDesc(Long piantaId);
    
    // Trova misurazioni in un range di date
    @Query("SELECT m FROM MisurazioneEntity m WHERE m.pianta.id = :piantaId AND m.dataMisurazione BETWEEN :start AND :end ORDER BY m.dataMisurazione DESC")
    List<MisurazioneEntity> findByPiantaIdAndDateRange(
        @Param("piantaId") Long piantaId,
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );
    
    // Trova tutte le misurazioni ordinate per data
    List<MisurazioneEntity> findAllByOrderByDataMisurazioneDesc();
}