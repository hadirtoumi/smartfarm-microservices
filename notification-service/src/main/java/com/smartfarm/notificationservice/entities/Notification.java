package com.smartfarm.notificationservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String destinataire;
    private String sujet;
    private String message;
    private LocalDateTime dateEnvoi;
    private Integer parcelleId;
    private String statut;      // ENVOYEE ou ECHEC (échec d'envoi de l'email)
    private Boolean lue;
}