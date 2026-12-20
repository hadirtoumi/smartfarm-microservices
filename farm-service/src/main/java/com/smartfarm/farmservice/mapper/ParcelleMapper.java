package com.smartfarm.farmservice.mapper;

import com.smartfarm.farmservice.dto.ParcelleDTO;
import com.smartfarm.farmservice.entities.Parcelle;
import org.springframework.stereotype.Component;

// Convertit Parcelle <-> ParcelleDTO
@Component
public class ParcelleMapper {

    public ParcelleDTO toDTO(Parcelle p) {
        return new ParcelleDTO(p.getId(), p.getNom(), p.getSuperficie(),
                p.getLocalisation(), p.getTypeSol());
    }

    public Parcelle toEntity(ParcelleDTO dto) {
        Parcelle p = new Parcelle();
        p.setId(dto.getId());
        p.setNom(dto.getNom());
        p.setSuperficie(dto.getSuperficie());
        p.setLocalisation(dto.getLocalisation());
        p.setTypeSol(dto.getTypeSol());
        return p;
    }
}