package com.smartfarm.sensorservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record MesureDTO(Integer id, Double valeur,
                        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime dateMesure,
                        Integer capteurId) {
}