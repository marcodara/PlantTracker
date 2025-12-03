package com.plantTracker.plantTracker.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;


@Entity
@Table(name = "pianta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PiantaEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_personale", nullable = false)
    private String nomePersonale;

    @ManyToOne
    @JoinColumn(name = "specie_id")
    private SpeciePiantaEntity specie;

    @Column(name = "specie_personalizzata")
    private String speciePersonalizzata;

    private String posizione;

    private String note;

    @ManyToMany(mappedBy = "piante")
    private Set<UtenteEntity> utenti;

    @OneToMany(mappedBy = "pianta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MisurazioneEntity> misurazioni = new ArrayList<>();
}
