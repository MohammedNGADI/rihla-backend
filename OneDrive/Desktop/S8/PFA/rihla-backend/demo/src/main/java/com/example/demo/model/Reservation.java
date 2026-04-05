package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    private LocalDateTime dateReservation;
    private String statut;

    @OneToOne
    @JoinColumn(name = "touriste_id")
    private TouristeSimple touriste;

    @ManyToOne
    @JoinColumn(name = "activite_id")
    private Activite activite;

    // Une réservation a un paiement
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "paiement_id")
    private Paiement paiement;

}
