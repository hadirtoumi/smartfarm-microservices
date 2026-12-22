package com.smartfarm.interventionservice.service;

import com.smartfarm.interventionservice.dto.InterventionDTO;
import com.smartfarm.interventionservice.entities.StatutIntervention;
import com.smartfarm.interventionservice.event.AlerteEvent;

import java.util.List;

public interface IServiceIntervention {
    List<InterventionDTO> getAll();
    List<InterventionDTO> getByParcelle(Integer parcelleId);
    InterventionDTO add(InterventionDTO dto);
    InterventionDTO changerStatut(Integer id, StatutIntervention statut);
    InterventionDTO creerDepuisAlerte(AlerteEvent event);
}