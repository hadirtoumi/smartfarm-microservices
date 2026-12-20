package com.smartfarm.farmservice.repository;

import com.smartfarm.farmservice.entities.Culture;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CultureRepository extends JpaRepository<Culture, Integer> {
    // Spring Data génère la requête à partir du nom : cultures d'une parcelle donnée
    List<Culture> findByParcelleId(Integer parcelleId);
}