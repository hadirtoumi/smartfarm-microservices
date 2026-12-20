package com.smartfarm.sensorservice.repository;

import com.smartfarm.sensorservice.entities.Mesure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MesureRepository extends JpaRepository<Mesure, Integer> {
    List<Mesure> findByCapteurIdOrderByDateMesureDesc(Integer capteurId);
}