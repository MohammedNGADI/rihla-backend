package com.example.demo.model;

import com.example.demo.model.enums.TypeTourisme;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Preference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPreference;

    @Enumerated(EnumType.STRING)
    private TypeTourisme typeTourisme;

    private Double bufget;
    private Integer nbJours;
    private String villeDepart;

    @OneToOne(mappedBy = "preference")
    private TouristeSimple touriste;

}
