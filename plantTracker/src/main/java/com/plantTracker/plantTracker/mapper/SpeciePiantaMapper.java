package com.plantTracker.plantTracker.mapper;

import com.plantTracker.plantTracker.dto.SpeciePiantaDTO;
import com.plantTracker.plantTracker.model.SpeciePiantaEntity;

public class SpeciePiantaMapper {

    public static SpeciePiantaDTO toDTO(SpeciePiantaEntity entity) {
        if (entity == null) return null;
        SpeciePiantaDTO dto = new SpeciePiantaDTO();
        dto.setId(entity.getId());
        dto.setNomeComune(entity.getNomeComune());
        dto.setNomeScientifico(entity.getNomeScientifico());
        return dto;
    }

    public static SpeciePiantaEntity toEntity(SpeciePiantaDTO dto) {
        if (dto == null) return null;
        SpeciePiantaEntity entity = new SpeciePiantaEntity();
        entity.setId(dto.getId());
        entity.setNomeComune(dto.getNomeComune());
        entity.setNomeScientifico(dto.getNomeScientifico());
        return entity;
    }
}
