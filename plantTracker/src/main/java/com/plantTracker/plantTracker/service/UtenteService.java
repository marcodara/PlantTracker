package com.plantTracker.plantTracker.service;

import com.plantTracker.plantTracker.dto.UtenteDTO;
import com.plantTracker.plantTracker.mapper.UtenteMapper;
import com.plantTracker.plantTracker.model.PiantaEntity;
import com.plantTracker.plantTracker.model.UtenteEntity;
import com.plantTracker.plantTracker.repository.PiantaRepository;
import com.plantTracker.plantTracker.repository.UtenteRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UtenteService {

	@Autowired
    private UtenteRepository utenteRepository;
    
	@Autowired
    private PiantaRepository piantaRepository;



    public List<UtenteDTO> getAllUtenti() {
        return utenteRepository.findAll().stream()
                .map(UtenteMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<UtenteDTO> getUtenteById(Long id) {
        return utenteRepository.findById(id).map(UtenteMapper::toDTO);
    }

    public UtenteDTO createUtente(UtenteDTO dto) {
        UtenteEntity entity = UtenteMapper.toEntity(dto);
        UtenteEntity saved = utenteRepository.save(entity);
        return UtenteMapper.toDTO(saved);
    }

    public UtenteDTO updateUtente(Long id, UtenteDTO dto) {
        return utenteRepository.findById(id).map(entity -> {
            entity.setNome(dto.getNome());
            entity.setEmail(dto.getEmail());
            // Password e altre logiche di sicurezza vanno gestite a parte
            UtenteEntity updated = utenteRepository.save(entity);
            return UtenteMapper.toDTO(updated);
        }).orElse(null);
    }

    public void deleteUtente(Long id) {
        utenteRepository.deleteById(id);
    }

    @Transactional
    public UtenteDTO aggiungiPianta(Long utenteId, Long piantaId) {
        UtenteEntity utente = utenteRepository.findById(utenteId).orElseThrow();
        PiantaEntity pianta = piantaRepository.findById(piantaId).orElseThrow();

        utente.getPiante().add(pianta);
        if (!pianta.getUtenti().contains(utente)) {
            pianta.getUtenti().add(utente);
        }

        return UtenteMapper.toDTO(utenteRepository.save(utente));
    }

    @Transactional
    public UtenteDTO rimuoviPianta(Long utenteId, Long piantaId) {
        UtenteEntity utente = utenteRepository.findById(utenteId).orElseThrow();
        PiantaEntity pianta = piantaRepository.findById(piantaId).orElseThrow();

        utente.getPiante().remove(pianta);
        pianta.getUtenti().remove(utente);

        return UtenteMapper.toDTO(utenteRepository.save(utente));
    }
}
