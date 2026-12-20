package com.smartfarm.sensorservice.dto;

import com.smartfarm.sensorservice.entities.TypeCapteur;

public record CapteurDTO(Integer id, String reference, TypeCapteur type,
                         Double seuilMin, Double seuilMax, Boolean actif, Integer parcelleId) {
}