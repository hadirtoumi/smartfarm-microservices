package com.smartfarm.sensorservice.service;

import com.smartfarm.sensorservice.dto.MesureDTO;
import com.smartfarm.sensorservice.entities.Capteur;
import com.smartfarm.sensorservice.entities.Mesure;
import com.smartfarm.sensorservice.repository.CapteurRepository;
import com.smartfarm.sensorservice.repository.MesureRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceMesure implements IServiceMesure {
    MesureRepository mesureRepository;
    CapteurRepository capteurRepository;

    private MesureDTO toDTO(Mesure m) {
        return new MesureDTO(m.getId(), m.getValeur(), m.getDateMesure(), m.getCapteur().getId());
    }

    @Override
    public MesureDTO add(MesureDTO dto) {
        Capteur capteur = capteurRepository.findById(dto.capteurId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Capteur introuvable : " + dto.capteurId()));
        if (Boolean.FALSE.equals(capteur.getActif()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce capteur est désactivé");

        Mesure m = new Mesure(null, dto.valeur(), dto.dateMesure(), capteur);
        Mesure saved = mesureRepository.save(m);

        // L'envoi d'une alerte RabbitMQ (seuil dépassé) sera ajouté à l'étape suivante, ici.
        return toDTO(saved);
    }

    @Override
    public List<MesureDTO> getByCapteur(Integer capteurId) {
        return mesureRepository.findByCapteurIdOrderByDateMesureDesc(capteurId)
                .stream().map(this::toDTO).toList();
    }
}