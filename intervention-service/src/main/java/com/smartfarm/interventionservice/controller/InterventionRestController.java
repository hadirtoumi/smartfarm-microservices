package com.smartfarm.interventionservice.controller;

import com.smartfarm.interventionservice.dto.InterventionDTO;
import com.smartfarm.interventionservice.entities.StatutIntervention;
import com.smartfarm.interventionservice.service.IServiceIntervention;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/intervention/")
@AllArgsConstructor
public class InterventionRestController {
    IServiceIntervention serviceIntervention;

    @GetMapping
    public List<InterventionDTO> getAll() {
        return serviceIntervention.getAll();
    }

    @GetMapping("parcelle/{parcelleId}")
    public List<InterventionDTO> getByParcelle(@PathVariable Integer parcelleId) {
        return serviceIntervention.getByParcelle(parcelleId);
    }

    @PostMapping("add")
    public InterventionDTO add(@RequestBody InterventionDTO dto) {
        return serviceIntervention.add(dto);
    }

    @PutMapping("{id}/statut")
    public InterventionDTO changerStatut(@PathVariable Integer id, @RequestParam StatutIntervention statut) {
        return serviceIntervention.changerStatut(id, statut);
    }
}