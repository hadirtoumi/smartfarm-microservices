package com.smartfarm.farmservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

// Entité JPA : une culture plantée sur une parcelle
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Culture {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private LocalDate dateSemis;
    private LocalDate dateRecoltePrevue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parcelle_id", nullable = false)
    private Parcelle parcelle;
}