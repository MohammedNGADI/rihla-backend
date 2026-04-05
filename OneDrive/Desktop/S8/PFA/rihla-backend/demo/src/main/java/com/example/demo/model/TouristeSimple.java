package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class TouristeSimple extends User {

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "preference_id", referencedColumnName = "idPreference")
    private Preference preference;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "chatbot_id", referencedColumnName = "idChatbot")
    private Chatbot chatbot;

    @OneToMany(mappedBy = "touriste")
    private List<Reservation> reservations;

    @OneToMany(mappedBy = "touriste")
    private List<Avis> avis;

}
