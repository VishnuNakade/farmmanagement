package com.example.farm.farmmanagement.controller;

import com.example.farm.farmmanagement.entity.Farm;
import com.example.farm.farmmanagement.service.FarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FarmController {
    @Autowired
    FarmService farmService;

    @PostMapping("/farm")
    public Farm addFarm(@RequestBody Farm farm){
        return farmService.addFarm(farm);
    }

    @GetMapping("/farm")
    public List<Farm> getAllFarm(){
        return farmService.getAllFarm();
    }

    @GetMapping("/farm/{id}")
    public Farm getFarmById(@PathVariable Long id){
        return farmService.getFarmById(id);
    }

    @PutMapping("/farm/{id}")
    public Farm updateFarmById(@RequestBody Farm farm,@PathVariable Long id){
        return farmService.updateFarmById(farm,id);
    }

    @DeleteMapping("/farm/{id}")
    public String deleteFarmById(@PathVariable Long id){
        farmService.deleteFarmById(id);
        return "Delete Farm Successfully";
    }

}
