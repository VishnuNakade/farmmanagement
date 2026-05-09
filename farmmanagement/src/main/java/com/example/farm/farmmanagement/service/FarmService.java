package com.example.farm.farmmanagement.service;

import com.example.farm.farmmanagement.entity.Farm;

import java.util.List;

public interface FarmService {
    Farm addFarm(Farm farm);

    List<Farm> getAllFarm();

    Farm getFarmById(Long id);

    Farm updateFarmById(Farm farm, Long id);

    String deleteFarmById(Long id);
}
