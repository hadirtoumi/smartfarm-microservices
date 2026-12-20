package com.smartfarm.farmservice.controller;

import com.smartfarm.farmservice.dto.ParcelleDTO;
import com.smartfarm.farmservice.service.IServiceParcelle;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parcelle/")
@AllArgsConstructor
public class ParcelleRestController {
    IServiceParcelle serviceParcelle;

    @GetMapping
    public List<ParcelleDTO> getAll() {
        return serviceParcelle.getAll();
    }

    // Appelé par sensor-service (OpenFeign) pour vérifier l'existence d'une parcelle
    @GetMapping("{id}")
    public ParcelleDTO getById(@PathVariable Integer id) {
        return serviceParcelle.getById(id);
    }

    @PostMapping("add")
    public ParcelleDTO add(@RequestBody ParcelleDTO dto) {
        return serviceParcelle.add(dto);
    }

    @PutMapping("{id}")
    public ParcelleDTO update(@PathVariable Integer id, @RequestBody ParcelleDTO dto) {
        return serviceParcelle.update(id, dto);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Integer id) {
        serviceParcelle.delete(id);
    }
}