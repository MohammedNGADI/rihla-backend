package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class Chatbot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChatbot;

    private String model;
    private String context;
    private String language;

    //@OneToOne(mappedBy = "chatbot")
    //private TouristeSimple touriste;
    
    @ElementCollection
    private List<String> history;

}