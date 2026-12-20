package com.smartfarm.sensorservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Mesure {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Double valeur;
    private LocalDateTime dateMesure;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "capteur_id", nullable = false)
    private Capteur capteur;
}