package com.smartfarm.farmservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CultureDTO {
    private Integer id;
    private String nom;
    private LocalDate dateSemis;
    private LocalDate dateRecoltePrevue;
    private Integer parcelleId;   // référence simple : on n'expose pas l'entité Parcelle
}