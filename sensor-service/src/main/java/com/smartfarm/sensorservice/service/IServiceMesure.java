package com.smartfarm.sensorservice.service;

import com.smartfarm.sensorservice.dto.MesureDTO;

import java.util.List;

public interface IServiceMesure {
    MesureDTO add(MesureDTO dto);
    List<MesureDTO> getByCapteur(Integer capteurId);
}