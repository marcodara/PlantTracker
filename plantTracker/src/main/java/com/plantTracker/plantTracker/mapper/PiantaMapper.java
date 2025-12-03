package com.plantTracker.plantTracker.mapper;

import com.plantTracker.plantTracker.dto.PiantaDTO;
import com.plantTracker.plantTracker.model.PiantaEntity;
import java.util.stream.Collectors;

public class PiantaMapper {

    public static PiantaDTO toDTO(PiantaEntity pianta) {
        if (pianta == null) return null;
        PiantaDTO dto = new PiantaDTO();
        dto.setId(pianta.getId());
        dto.setNomePersonale(pianta.getNomePersonale());
        dto.setSpecie(SpeciePiantaMapper.toDTO(pianta.getSpecie())); // ok
        dto.setSpeciePersonalizzata(pianta.getSpeciePersonalizzata());
        dto.setPosizione(pianta.getPosizione());
        dto.setNote(pianta.getNote());

        if (pianta.getMisurazioni() != null) {
            dto.setMisurazioni(
                pianta.getMisurazioni()
                      .stream()
                      .map(MisurazioneMapper::toDTO)
                      .collect(Collectors.toList())
            );
        }

        return dto;
    }

    public static PiantaEntity toEntity(PiantaDTO dto) {
        if (dto == null) return null;
        PiantaEntity pianta = new PiantaEntity();
        pianta.setId(dto.getId());
        pianta.setNomePersonale(dto.getNomePersonale());
        pianta.setSpecie(SpeciePiantaMapper.toEntity(dto.getSpecie()));
        pianta.setSpeciePersonalizzata(dto.getSpeciePersonalizzata());
        pianta.setPosizione(dto.getPosizione());
        pianta.setNote(dto.getNote());
        return pianta;
    }
}
