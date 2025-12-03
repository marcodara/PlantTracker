package com.plantTracker.plantTracker.service;

import com.plantTracker.plantTracker.model.MisurazioneEntity;
import com.plantTracker.plantTracker.repository.MisurazioneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MisurazioneService {
    
    private final MisurazioneRepository misurazioneRepository;
    
    // Recupera tutte le misurazioni
    public List<MisurazioneEntity> getAllMisurazioni() {
        return misurazioneRepository.findAllByOrderByDataMisurazioneDesc();
    }
    
    // Recupera una misurazione per ID
    public Optional<MisurazioneEntity> getMisurazioneById(Long id) {
        return misurazioneRepository.findById(id);
    }
    
    // Recupera misurazioni per pianta
    public List<MisurazioneEntity> getMisurazioniByPianta(Long piantaId) {
        return misurazioneRepository.findByPiantaIdOrderByDataMisurazioneDesc(piantaId);
    }
    
    // Recupera le ultime 10 misurazioni per pianta
    public List<MisurazioneEntity> getUltimeMisurazioni(Long piantaId) {
        return misurazioneRepository.findTop10ByPiantaIdOrderByDataMisurazioneDesc(piantaId);
    }
    
    // Recupera misurazioni in un range di date
    public List<MisurazioneEntity> getMisurazioniByDateRange(Long piantaId, LocalDateTime start, LocalDateTime end) {
        return misurazioneRepository.findByPiantaIdAndDateRange(piantaId, start, end);
    }
    
    // Salva una nuova misurazione
    @Transactional
    public MisurazioneEntity saveMisurazione(MisurazioneEntity misurazione) {
        if (misurazione.getDataMisurazione() == null) {
            misurazione.setDataMisurazione(LocalDateTime.now());
        }
        return misurazioneRepository.save(misurazione);
    }
    
    // Elimina una misurazione
    @Transactional
    public void deleteMisurazione(Long id) {
        misurazioneRepository.deleteById(id);
    }
}