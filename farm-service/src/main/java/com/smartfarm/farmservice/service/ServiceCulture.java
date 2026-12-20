package com.smartfarm.farmservice.service;

import com.smartfarm.farmservice.dto.CultureDTO;
import com.smartfarm.farmservice.entities.Culture;
import com.smartfarm.farmservice.entities.Parcelle;
import com.smartfarm.farmservice.mapper.CultureMapper;
import com.smartfarm.farmservice.repository.CultureRepository;
import com.smartfarm.farmservice.repository.ParcelleRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceCulture implements IServiceCulture {
    CultureRepository cultureRepository;
    ParcelleRepository parcelleRepository;
    CultureMapper cultureMapper;

    @Override
    public List<CultureDTO> getByParcelle(Integer parcelleId) {
        return cultureRepository.findByParcelleId(parcelleId).stream().map(cultureMapper::toDTO).toList();
    }

    @Override
    public CultureDTO add(CultureDTO dto) {
        // La parcelle référencée doit exister
        Parcelle parcelle = parcelleRepository.findById(dto.getParcelleId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Parcelle introuvable : " + dto.getParcelleId()));
        dto.setId(null);
        Culture culture = cultureMapper.toEntity(dto);
        culture.setParcelle(parcelle);
        return cultureMapper.toDTO(cultureRepository.save(culture));
    }

    @Override
    public void delete(Integer id) {
        if (!cultureRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Culture introuvable : " + id);
        cultureRepository.deleteById(id);
    }
}