package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class Circuit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCircuit;

    private String titre;
    private String description;
    private Double prixTotal;
    private Integer dureeEstimee;

    @ManyToMany
    @JoinTable(name = "circuit_activite", joinColumns = @JoinColumn(name = "circuit_id"), inverseJoinColumns = @JoinColumn(name = "activite_id"))
    private List<Activite> activites;

    @ManyToOne
    @JoinColumn(name = "pro_id")
    private UtilisateurPro createur;

}
