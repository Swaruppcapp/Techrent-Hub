package com.techrent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.techrent.entity.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}