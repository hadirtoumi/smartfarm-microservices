package com.smartfarm.farmservice.service;

import com.smartfarm.farmservice.dto.ParcelleDTO;

import java.util.List;

public interface IServiceParcelle {
    List<ParcelleDTO> getAll();
    ParcelleDTO getById(Integer id);
    ParcelleDTO add(ParcelleDTO dto);
    ParcelleDTO update(Integer id, ParcelleDTO dto);
    void delete(Integer id);
}