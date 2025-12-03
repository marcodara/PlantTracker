package com.plantTracker.plantTracker.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UtenteDTO {
    private Long id;
    private String nome;
    private String email;
    private LocalDateTime dataRegistrazione;
    private List<PiantaDTO> piante;
}
