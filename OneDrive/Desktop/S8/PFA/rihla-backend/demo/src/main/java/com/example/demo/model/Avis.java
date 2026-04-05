package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAvis;

    private Integer note;
    private String commentaire;
    private LocalDateTime datePublication;

    @ManyToOne
    @JoinColumn(name = "touriste_id")
    private TouristeSimple touriste;

    @ManyToOne
    @JoinColumn(name = "activite_id")
    private Activite activite;

}
