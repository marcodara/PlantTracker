package com.plantTracker.plantTracker.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PiantaDTO {
    private Long id;
    private String nomePersonale;
    private SpeciePiantaDTO specie;
    private String speciePersonalizzata;
    private String posizione;
    private String note;
    private List<MisurazioneDTO> misurazioni;
}
