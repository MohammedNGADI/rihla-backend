package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDestination;

    private String nomDestination;
    private String description;
    private String image;

    @OneToMany(mappedBy = "destination")
    private List<Activite> activites;

}
