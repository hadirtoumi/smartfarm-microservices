package com.smartfarm.interventionservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Intervention {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private TypeIntervention type;

    private String description;

    @Enumerated(EnumType.STRING)
    private StatutIntervention statut;

    private LocalDateTime datePrevue;
    private LocalDateTime dateCreation;
    private String origine;          // MANUELLE ou ALERTE
    private Integer parcelleId;      // référence vers farm-service
}