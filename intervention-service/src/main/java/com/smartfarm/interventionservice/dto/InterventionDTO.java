package com.smartfarm.interventionservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.smartfarm.interventionservice.entities.StatutIntervention;
import com.smartfarm.interventionservice.entities.TypeIntervention;

import java.time.LocalDateTime;

public record InterventionDTO(
        Integer id,
        TypeIntervention type,
        String description,
        StatutIntervention statut,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime datePrevue,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime dateCreation,
        String origine,
        Integer parcelleId) {
}