package com.smartfarm.sensorservice.controller;

import com.smartfarm.sensorservice.dto.CapteurDTO;
import com.smartfarm.sensorservice.service.IServiceCapteur;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/capteur/")
@AllArgsConstructor
public class CapteurRestController {
    IServiceCapteur serviceCapteur;

    @GetMapping
    public List<CapteurDTO> getAll() {
        return serviceCapteur.getAll();
    }

    @GetMapping("{id}")
    public CapteurDTO getById(@PathVariable Integer id) {
        return serviceCapteur.getById(id);
    }

    @GetMapping("parcelle/{parcelleId}")
    public List<CapteurDTO> getByParcelle(@PathVariable Integer parcelleId) {
        return serviceCapteur.getByParcelle(parcelleId);
    }

    @PostMapping("add")
    public CapteurDTO add(@RequestBody CapteurDTO dto) {
        return serviceCapteur.add(dto);
    }
}