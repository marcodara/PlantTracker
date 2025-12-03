package com.plantTracker.plantTracker.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MisurazioneDTO {
    private Long id;
    private LocalDateTime dataMisurazione;
    private Double temperatura;
    private Double umidita;
    private Double luminosita;
}
