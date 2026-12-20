package com.smartfarm.sensorservice.service;

import com.smartfarm.sensorservice.dto.CapteurDTO;

import java.util.List;

public interface IServiceCapteur {
    List<CapteurDTO> getAll();
    CapteurDTO getById(Integer id);
    List<CapteurDTO> getByParcelle(Integer parcelleId);
    CapteurDTO add(CapteurDTO dto);
}