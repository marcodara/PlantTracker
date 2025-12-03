package com.plantTracker.plantTracker.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "misurazione")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MisurazioneEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pianta_id", nullable = false)
    private PiantaEntity pianta;

    @Column(name = "data_misurazione", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime dataMisurazione;

    private Double temperatura;
    private Double umidita;
    private Double luminosita;
}
