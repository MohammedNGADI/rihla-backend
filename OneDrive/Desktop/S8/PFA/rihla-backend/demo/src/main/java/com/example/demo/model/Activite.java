package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class Activite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idActivite;

    private String nom;
    private String description;
    private Double prix;
    private String localisation;

    @ManyToOne
    @JoinColumn(name = "pro_id")
    private UtilisateurPro pro;

    @OneToMany(mappedBy = "activite", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    @ManyToOne
    @JoinColumn(name = "destination_id")
    private Destination destination;

    @OneToMany(mappedBy = "activite")
    private List<Avis> avis;

    @ManyToMany(mappedBy = "activites")
    private List<Circuit> circuits;

}
