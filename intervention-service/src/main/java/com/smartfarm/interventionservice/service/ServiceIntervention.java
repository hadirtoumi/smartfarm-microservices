package com.smartfarm.interventionservice.service;

import com.smartfarm.interventionservice.clients.FarmRestClient;
import com.smartfarm.interventionservice.dto.InterventionDTO;
import com.smartfarm.interventionservice.entities.Intervention;
import com.smartfarm.interventionservice.entities.StatutIntervention;
import com.smartfarm.interventionservice.entities.TypeIntervention;
import com.smartfarm.interventionservice.event.AlerteEvent;
import com.smartfarm.interventionservice.repository.InterventionRepository;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ServiceIntervention implements IServiceIntervention {
    InterventionRepository interventionRepository;
    FarmRestClient farmRestClient;

    private InterventionDTO toDTO(Intervention i) {
        return new InterventionDTO(i.getId(), i.getType(), i.getDescription(), i.getStatut(),
                i.getDatePrevue(), i.getDateCreation(), i.getOrigine(), i.getParcelleId());
    }

    @Override
    public List<InterventionDTO> getAll() {
        return interventionRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<InterventionDTO> getByParcelle(Integer parcelleId) {
        return interventionRepository.findByParcelleId(parcelleId).stream().map(this::toDTO).toList();
    }

    @Override
    public InterventionDTO add(InterventionDTO dto) {
        // Appel SYNCHRONE : la parcelle doit exister dans farm-service
        try {
            farmRestClient.getParcelleById(dto.parcelleId());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "La parcelle " + dto.parcelleId() + " n'existe pas dans farm-service");
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "farm-service est indisponible");
        }
        Intervention i = new Intervention(null, dto.type(), dto.description(),
                dto.statut() == null ? StatutIntervention.PLANIFIEE : dto.statut(),
                dto.datePrevue(), LocalDateTime.now(), "MANUELLE", dto.parcelleId());
        return toDTO(interventionRepository.save(i));
    }

    @Override
    public InterventionDTO changerStatut(Integer id, StatutIntervention statut) {
        Intervention i = interventionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Intervention introuvable : " + id));
        i.setStatut(statut);
        return toDTO(interventionRepository.save(i));
    }

    // Appelé par le listener RabbitMQ : crée une intervention PROPOSEE à partir d'une alerte
    @Override
    public InterventionDTO creerDepuisAlerte(AlerteEvent e) {
        TypeIntervention type;
        String conseil;
        if ("HUMIDITE".equals(e.getTypeCapteur())) {
            boolean trop_sec = "SEUIL_MIN_DEPASSE".equals(e.getNiveau());
            type = trop_sec ? TypeIntervention.IRRIGATION : TypeIntervention.CONTROLE;
            conseil = trop_sec ? "Sol trop sec : irriguer la parcelle" : "Sol trop humide : contrôler le drainage";
        } else if ("PH".equals(e.getTypeCapteur())) {
            type = TypeIntervention.TRAITEMENT;
            conseil = "pH hors plage : prévoir un amendement du sol";
        } else {
            type = TypeIntervention.CONTROLE;
            conseil = "Température hors plage : contrôler la parcelle";
        }
        // Évite les doublons : une proposition identique est déjà en attente sur cette parcelle
        if (interventionRepository.existsByParcelleIdAndTypeAndStatut(
                e.getParcelleId(), type, StatutIntervention.PROPOSEE)) {
            System.out.println("Intervention similaire déjà proposée : alerte ignorée");
            return null;
        }
        String description = conseil + " (capteur " + e.getReference() + ", valeur " + e.getValeur() + ")";
        Intervention i = new Intervention(null, type, description, StatutIntervention.PROPOSEE,
                LocalDateTime.now().plusDays(1), LocalDateTime.now(), "ALERTE", e.getParcelleId());
        return toDTO(interventionRepository.save(i));
    }
}