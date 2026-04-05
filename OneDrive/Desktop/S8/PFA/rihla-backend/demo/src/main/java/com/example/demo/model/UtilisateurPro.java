package com.example.demo.model;

import com.example.demo.model.enums.StatutPro;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class UtilisateurPro extends User {

    private String entrprise;

    @Enumerated(EnumType.STRING)
    private StatutPro statut;

    @OneToMany(mappedBy = "pro")
    private List<Activite> activites;

    @OneToMany(mappedBy = "createur")
    private List<Circuit> circuitsCrees;

}
