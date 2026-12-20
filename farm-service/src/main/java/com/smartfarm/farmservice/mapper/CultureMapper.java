package com.smartfarm.farmservice.mapper;

import com.smartfarm.farmservice.dto.CultureDTO;
import com.smartfarm.farmservice.entities.Culture;
import org.springframework.stereotype.Component;

// Convertit Culture <-> CultureDTO (la parcelle est affectée par le service)
@Component
public class CultureMapper {

    public CultureDTO toDTO(Culture c) {
        return new CultureDTO(c.getId(), c.getNom(), c.getDateSemis(),
                c.getDateRecoltePrevue(), c.getParcelle().getId());
    }

    public Culture toEntity(CultureDTO dto) {
        Culture c = new Culture();
        c.setId(dto.getId());
        c.setNom(dto.getNom());
        c.setDateSemis(dto.getDateSemis());
        c.setDateRecoltePrevue(dto.getDateRecoltePrevue());
        return c;
    }
}