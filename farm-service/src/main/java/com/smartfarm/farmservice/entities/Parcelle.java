package com.smartfarm.farmservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

// Entité JPA : une parcelle agricole
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Parcelle {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;            // Integer (et non int) : évite l'erreur 400 sur le POST
    private String nom;
    private Double superficie;     // en hectares
    private String localisation;
    private String typeSol;

    // Une parcelle peut porter plusieurs cultures
    @OneToMany(mappedBy = "parcelle", cascade = CascadeType.REMOVE)
    private List<Culture> cultures = new ArrayList<>();
}