package com.plantTracker.plantTracker.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpeciePiantaDTO {
    private Long id;
    private String nomeComune;
    private String nomeScientifico;
    private List<PiantaDTO> piante;
}
