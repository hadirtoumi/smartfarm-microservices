package com.smartfarm.sensorservice.clients;

import com.smartfarm.sensorservice.model.Parcelle;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// "FARM-SERVICE" = nom du service dans Eureka : Feign le résout et équilibre la charge
@FeignClient(name = "FARM-SERVICE")
public interface FarmRestClient {

    @GetMapping("/api/parcelle/{id}")
    Parcelle getParcelleById(@PathVariable("id") Integer id);
}