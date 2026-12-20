package com.smartfarm.sensorservice.repository;

import com.smartfarm.sensorservice.entities.Capteur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CapteurRepository extends JpaRepository<Capteur, Integer> {
    List<Capteur> findByParcelleId(Integer parcelleId);
    boolean existsByReference(String reference);
}