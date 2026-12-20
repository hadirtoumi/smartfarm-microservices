package com.smartfarm.sensorservice.controller;

import com.smartfarm.sensorservice.dto.MesureDTO;
import com.smartfarm.sensorservice.service.IServiceMesure;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mesure/")
@AllArgsConstructor
public class MesureRestController {
    IServiceMesure serviceMesure;

    @PostMapping("add")
    public MesureDTO add(@RequestBody MesureDTO dto) {
        return serviceMesure.add(dto);
    }

    @GetMapping("capteur/{capteurId}")
    public List<MesureDTO> getByCapteur(@PathVariable Integer capteurId) {
        return serviceMesure.getByCapteur(capteurId);
    }
}