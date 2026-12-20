package com.smartfarm.sensorservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Capteur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String reference;

    @Enumerated(EnumType.STRING)        // stocké en texte : HUMIDITE, TEMPERATURE, PH
    private TypeCapteur type;

    private Double seuilMin;
    private Double seuilMax;
    private Boolean actif;

    // Référence vers la parcelle de farm-service (pas de jointure : autre base de données)
    private Integer parcelleId;
}