package com.plantTracker.plantTracker.service;

import com.plantTracker.plantTracker.dto.PiantaDTO;
import com.plantTracker.plantTracker.mapper.PiantaMapper;
import com.plantTracker.plantTracker.mapper.SpeciePiantaMapper;
import com.plantTracker.plantTracker.model.PiantaEntity;
import com.plantTracker.plantTracker.repository.PiantaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PiantaService {

	@Autowired
    private PiantaRepository piantaRepository;


    public List<PiantaDTO> getAllPiante() {
        return piantaRepository.findAll().stream()
                .map(PiantaMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<PiantaDTO> getPiantaById(Long id) {
        return piantaRepository.findById(id).map(PiantaMapper::toDTO);
    }

    public PiantaDTO createPianta(PiantaDTO dto) {
        PiantaEntity entity = PiantaMapper.toEntity(dto);
        return PiantaMapper.toDTO(piantaRepository.save(entity));
    }

    public PiantaDTO updatePianta(Long id, PiantaDTO dto) {
        return piantaRepository.findById(id).map(entity -> {
            entity.setNomePersonale(dto.getNomePersonale());
            entity.setSpecie(SpeciePiantaMapper.toEntity(dto.getSpecie()));
            entity.setSpeciePersonalizzata(dto.getSpeciePersonalizzata());
            entity.setPosizione(dto.getPosizione());
            entity.setNote(dto.getNote());
            PiantaEntity updated = piantaRepository.save(entity);
            return PiantaMapper.toDTO(updated);
        }).orElse(null);
    }

    public void deletePianta(Long id) {
        piantaRepository.deleteById(id);
    }
    
    public List<PiantaDTO> getPianteByUtente(Long utenteId) {
        return piantaRepository.findAllByUtenti_Id(utenteId)
                .stream()
                .map(PiantaMapper::toDTO)
                .collect(Collectors.toList());
    }
}
