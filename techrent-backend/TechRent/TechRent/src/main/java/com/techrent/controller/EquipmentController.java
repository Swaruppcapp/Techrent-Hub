package com.techrent.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.techrent.entity.Equipment;
import com.techrent.repository.EquipmentRepository;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    @Autowired
    private EquipmentRepository equipmentRepo;

    @PostMapping
    public Equipment saveEquipment(@RequestBody Equipment equipment) {
        return equipmentRepo.save(equipment);
    }

    @GetMapping
    public List<Equipment> getAllEquipment() {
        return equipmentRepo.findAll();
    }
}