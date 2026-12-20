package com.smartfarm.sensorservice.model;

// Vue partielle d'une parcelle, reçue de farm-service (ce n'est pas une entité)
public record Parcelle(Integer id, String nom, Double superficie, String localisation, String typeSol) {
}