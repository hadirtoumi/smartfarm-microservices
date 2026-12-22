package com.smartfarm.interventionservice.repository;

import com.smartfarm.interventionservice.entities.Intervention;
import com.smartfarm.interventionservice.entities.StatutIntervention;
import com.smartfarm.interventionservice.entities.TypeIntervention;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterventionRepository extends JpaRepository<Intervention, Integer> {
    List<Intervention> findByParcelleId(Integer parcelleId);
    List<Intervention> findByStatut(com.smartfarm.interventionservice.entities.StatutIntervention statut);
    boolean existsByParcelleIdAndTypeAndStatut(Integer parcelleId, TypeIntervention type, StatutIntervention statut);
}