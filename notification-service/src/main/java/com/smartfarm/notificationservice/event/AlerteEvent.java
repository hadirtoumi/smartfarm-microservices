package com.smartfarm.notificationservice.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AlerteEvent {
    private Integer capteurId;
    private String reference;
    private String typeCapteur;
    private Double valeur;
    private Double seuilMin;
    private Double seuilMax;
    private String niveau;
    private Integer parcelleId;
    private LocalDateTime dateMesure;
}