package com.plantTracker.plantTracker.service;

import com.plantTracker.plantTracker.dto.SpeciePiantaDTO;
import com.plantTracker.plantTracker.mapper.SpeciePiantaMapper;
import com.plantTracker.plantTracker.model.SpeciePiantaEntity;
import com.plantTracker.plantTracker.repository.SpeciePiantaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SpeciePiantaService {

	@Autowired
    private SpeciePiantaRepository repository;


    public List<SpeciePiantaDTO> getAllSpecie() {
        return repository.findAll().stream()
                .map(SpeciePiantaMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<SpeciePiantaDTO> getSpecieById(Long id) {
        return repository.findById(id).map(SpeciePiantaMapper::toDTO);
    }

    public SpeciePiantaDTO createSpecie(SpeciePiantaDTO dto) {
        SpeciePiantaEntity entity = SpeciePiantaMapper.toEntity(dto);
        return SpeciePiantaMapper.toDTO(repository.save(entity));
    }

    public SpeciePiantaDTO updateSpecie(Long id, SpeciePiantaDTO dto) {
        return repository.findById(id).map(entity -> {
            entity.setNomeComune(dto.getNomeComune());
            entity.setNomeScientifico(dto.getNomeScientifico());
            SpeciePiantaEntity updated = repository.save(entity);
            return SpeciePiantaMapper.toDTO(updated);
        }).orElse(null);
    }

    public void deleteSpecie(Long id) {
        repository.deleteById(id);
    }
}
