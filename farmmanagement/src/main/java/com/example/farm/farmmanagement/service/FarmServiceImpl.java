package com.example.farm.farmmanagement.service;

import com.example.farm.farmmanagement.entity.Farm;
import com.example.farm.farmmanagement.repository.FarmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FarmServiceImpl implements FarmService {

    @Autowired
    FarmRepository farmRepository;

    @Override
    public Farm addFarm(Farm farm) {
        return farmRepository.save(farm);
    }

    @Override
    public List<Farm> getAllFarm() {
        return farmRepository.findAll();
    }

    @Override
    public Farm getFarmById(Long id) {
        return farmRepository.findById(id).orElse(null);
    }

    @Override
    public Farm updateFarmById(Farm farm, Long id) {
        Farm f = farmRepository.findById(id).orElse(null);
        f.setName(farm.getName());
        f.setArea(farm.getArea());
        return farmRepository.save(f);
    }

    @Override
    public String deleteFarmById(Long id) {
        farmRepository.deleteById(id);
        return "Delete Farm Successfully";
    }
}
