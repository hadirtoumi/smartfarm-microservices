package com.smartfarm.sensorservice.service;

import com.smartfarm.sensorservice.clients.FarmRestClient;
import com.smartfarm.sensorservice.dto.CapteurDTO;
import com.smartfarm.sensorservice.entities.Capteur;
import com.smartfarm.sensorservice.repository.CapteurRepository;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceCapteur implements IServiceCapteur {
    CapteurRepository capteurRepository;
    FarmRestClient farmRestClient;      // client OpenFeign vers farm-service

    // Conversions entité <-> DTO
    private CapteurDTO toDTO(Capteur c) {
        return new CapteurDTO(c.getId(), c.getReference(), c.getType(),
                c.getSeuilMin(), c.getSeuilMax(), c.getActif(), c.getParcelleId());
    }

    @Override
    public List<CapteurDTO> getAll() {
        return capteurRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public CapteurDTO getById(Integer id) {
        return capteurRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Capteur introuvable : " + id));
    }

    @Override
    public List<CapteurDTO> getByParcelle(Integer parcelleId) {
        return capteurRepository.findByParcelleId(parcelleId).stream().map(this::toDTO).toList();
    }

    @Override
    public CapteurDTO add(CapteurDTO dto) {
        // Communication SYNCHRONE : on vérifie auprès de farm-service que la parcelle existe
        try {
            farmRestClient.getParcelleById(dto.parcelleId());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "La parcelle " + dto.parcelleId() + " n'existe pas dans farm-service");
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "farm-service est indisponible");
        }
        if (capteurRepository.existsByReference(dto.reference()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Référence déjà utilisée : " + dto.reference());

        Capteur c = new Capteur(null, dto.reference(), dto.type(), dto.seuilMin(), dto.seuilMax(),
                dto.actif() == null ? Boolean.TRUE : dto.actif(), dto.parcelleId());
        return toDTO(capteurRepository.save(c));
    }
}