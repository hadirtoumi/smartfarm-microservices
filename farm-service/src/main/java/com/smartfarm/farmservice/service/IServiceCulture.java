package com.smartfarm.farmservice.service;

import com.smartfarm.farmservice.dto.CultureDTO;

import java.util.List;

public interface IServiceCulture {
    List<CultureDTO> getByParcelle(Integer parcelleId);
    CultureDTO add(CultureDTO dto);
    void delete(Integer id);
}