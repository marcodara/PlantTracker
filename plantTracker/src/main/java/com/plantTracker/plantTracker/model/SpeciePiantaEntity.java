package com.plantTracker.plantTracker.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "specie_pianta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpeciePiantaEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_comune", nullable = false)
    private String nomeComune;

    @Column(name = "nome_scientifico")
    private String nomeScientifico;

    @OneToMany(mappedBy = "specie")
    private List<PiantaEntity> piante = new ArrayList<>();
}
