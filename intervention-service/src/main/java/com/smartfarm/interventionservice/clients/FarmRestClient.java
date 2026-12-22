package com.smartfarm.interventionservice.clients;

import com.smartfarm.interventionservice.model.Parcelle;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "FARM-SERVICE")
public interface FarmRestClient {
    @GetMapping("/api/parcelle/{id}")
    Parcelle getParcelleById(@PathVariable("id") Integer id);
}