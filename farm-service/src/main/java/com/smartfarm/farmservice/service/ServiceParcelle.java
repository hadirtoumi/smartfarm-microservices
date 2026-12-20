package com.smartfarm.farmservice.service;

import com.smartfarm.farmservice.dto.ParcelleDTO;
import com.smartfarm.farmservice.entities.Parcelle;
import com.smartfarm.farmservice.mapper.ParcelleMapper;
import com.smartfarm.farmservice.repository.ParcelleRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceParcelle implements IServiceParcelle {
    ParcelleRepository parcelleRepository;
    ParcelleMapper parcelleMapper;

    @Override
    public List<ParcelleDTO> getAll() {
        return parcelleRepository.findAll().stream().map(parcelleMapper::toDTO).toList();
    }

    @Override
    public ParcelleDTO getById(Integer id) {
        // 404 si la parcelle n'existe pas : sensor-service s'appuiera sur ce code
        Parcelle p = parcelleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Parcelle introuvable : " + id));
        return parcelleMapper.toDTO(p);
    }

    @Override
    public ParcelleDTO add(ParcelleDTO dto) {
        dto.setId(null);   // l'identifiant est généré par la base
        return parcelleMapper.toDTO(parcelleRepository.save(parcelleMapper.toEntity(dto)));
    }

    @Override
    public ParcelleDTO update(Integer id, ParcelleDTO dto) {
        if (!parcelleRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Parcelle introuvable : " + id);
        dto.setId(id);
        return parcelleMapper.toDTO(parcelleRepository.save(parcelleMapper.toEntity(dto)));
    }

    @Override
    public void delete(Integer id) {
        if (!parcelleRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Parcelle introuvable : " + id);
        parcelleRepository.deleteById(id);
    }
}