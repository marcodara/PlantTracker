package com.plantTracker.plantTracker.mapper;

import com.plantTracker.plantTracker.dto.UtenteDTO;
import com.plantTracker.plantTracker.model.UtenteEntity;
import java.util.stream.Collectors;

public class UtenteMapper {

    public static UtenteDTO toDTO(UtenteEntity entity) {
        if (entity == null) return null;
        UtenteDTO dto = new UtenteDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setEmail(entity.getEmail());
        dto.setDataRegistrazione(entity.getDataRegistrazione());
        dto.setPiante(
            entity.getPiante()
                  .stream()
                  .map(PiantaMapper::toDTO)
                  .collect(Collectors.toList())
        );
        return dto;
    }

    public static UtenteEntity toEntity(UtenteDTO dto) {
        if (dto == null) return null;
        UtenteEntity entity = new UtenteEntity();
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setDataRegistrazione(dto.getDataRegistrazione());
        return entity;
    }
}
