package com.smartfarm.sensorservice.service;

import com.smartfarm.sensorservice.config.RabbitConfig;
import com.smartfarm.sensorservice.dto.MesureDTO;
import com.smartfarm.sensorservice.entities.Capteur;
import com.smartfarm.sensorservice.entities.Mesure;
import com.smartfarm.sensorservice.event.AlerteEvent;
import com.smartfarm.sensorservice.repository.CapteurRepository;
import com.smartfarm.sensorservice.repository.MesureRepository;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceMesure implements IServiceMesure {
    MesureRepository mesureRepository;
    CapteurRepository capteurRepository;
    RabbitTemplate rabbitTemplate;      // pour publier les messages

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

        Mesure saved = mesureRepository.save(new Mesure(null, dto.valeur(), dto.dateMesure(), capteur));

        // Communication ASYNCHRONE : on publie l'alerte et on n'attend aucune réponse
        verifierSeuils(saved, capteur);
        return toDTO(saved);
    }

    // Publie un AlerteEvent si la valeur sort de la plage définie pour le capteur
    private void verifierSeuils(Mesure m, Capteur c) {
        String niveau = null;
        if (c.getSeuilMax() != null && m.getValeur() > c.getSeuilMax())
            niveau = "SEUIL_MAX_DEPASSE";
        else if (c.getSeuilMin() != null && m.getValeur() < c.getSeuilMin())
            niveau = "SEUIL_MIN_DEPASSE";

        if (niveau != null) {
            AlerteEvent event = new AlerteEvent(c.getId(), c.getReference(), c.getType().name(),
                    m.getValeur(), c.getSeuilMin(), c.getSeuilMax(), niveau,
                    c.getParcelleId(), m.getDateMesure());
            rabbitTemplate.convertAndSend(RabbitConfig.SMARTFARM_EXCHANGE,
                    RabbitConfig.ROUTING_KEY_ALERTE, event);
        }
    }

    @Override
    public List<MesureDTO> getByCapteur(Integer capteurId) {
        return mesureRepository.findByCapteurIdOrderByDateMesureDesc(capteurId)
                .stream().map(this::toDTO).toList();
    }
}