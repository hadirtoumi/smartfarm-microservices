package com.smartfarm.farmservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ParcelleDTO {
    private Integer id;
    private String nom;
    private Double superficie;
    private String localisation;
    private String typeSol;
}