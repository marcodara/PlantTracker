package com.plantTracker.plantTracker.mapper;

import com.plantTracker.plantTracker.dto.MisurazioneDTO;
import com.plantTracker.plantTracker.model.MisurazioneEntity;

public class MisurazioneMapper {

    public static MisurazioneDTO toDTO(MisurazioneEntity entity) {
        if (entity == null) return null;
        MisurazioneDTO dto = new MisurazioneDTO();
        dto.setId(entity.getId());
        dto.setDataMisurazione(entity.getDataMisurazione());
        dto.setTemperatura(entity.getTemperatura());
        dto.setUmidita(entity.getUmidita());
        dto.setLuminosita(entity.getLuminosita());
        return dto;
    }

    public static MisurazioneEntity toEntity(MisurazioneDTO dto) {
        if (dto == null) return null;
        MisurazioneEntity entity = new MisurazioneEntity();
        entity.setId(dto.getId());
        entity.setDataMisurazione(dto.getDataMisurazione());
        entity.setTemperatura(dto.getTemperatura());
        entity.setUmidita(dto.getUmidita());
        entity.setLuminosita(dto.getLuminosita());
        return entity;
    }
}
