package com.smartfarm.farmservice.repository;

import com.smartfarm.farmservice.entities.Parcelle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParcelleRepository extends JpaRepository<Parcelle, Integer> {
}