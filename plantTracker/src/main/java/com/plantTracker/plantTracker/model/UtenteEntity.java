package com.plantTracker.plantTracker.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "utente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UtenteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "data_registrazione", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime dataRegistrazione;

    @ManyToMany
    @JoinTable(
        name = "utente_pianta",
        joinColumns = @JoinColumn(name = "utente_id"),
        inverseJoinColumns = @JoinColumn(name = "pianta_id")
    )
    private List<PiantaEntity> piante = new ArrayList<>();
    
    @ManyToOne
    @JoinColumn(name = "ruolo_id")
    private RuoloEntity ruolo;
}

