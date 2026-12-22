package com.smartfarm.sensorservice.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

// Message publié dans RabbitMQ quand une mesure dépasse un seuil
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AlerteEvent {
    private Integer capteurId;
    private String reference;
    private String typeCapteur;
    private Double valeur;
    private Double seuilMin;
    private Double seuilMax;
    private String niveau;          // SEUIL_MAX_DEPASSE ou SEUIL_MIN_DEPASSE
    private Integer parcelleId;
    private LocalDateTime dateMesure;
}