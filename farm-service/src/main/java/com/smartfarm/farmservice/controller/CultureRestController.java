package com.smartfarm.farmservice.controller;

import com.smartfarm.farmservice.dto.CultureDTO;
import com.smartfarm.farmservice.service.IServiceCulture;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/culture/")
@AllArgsConstructor
public class CultureRestController {
    IServiceCulture serviceCulture;

    @GetMapping("parcelle/{parcelleId}")
    public List<CultureDTO> getByParcelle(@PathVariable Integer parcelleId) {
        return serviceCulture.getByParcelle(parcelleId);
    }

    @PostMapping("add")
    public CultureDTO add(@RequestBody CultureDTO dto) {
        return serviceCulture.add(dto);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Integer id) {
        serviceCulture.delete(id);
    }
}