package com.techrent.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techrent.entity.Equipment;
import com.techrent.entity.Rental;
import com.techrent.repository.EquipmentRepository;
import com.techrent.repository.RentalRepository;

@RestController
@RequestMapping("/api/rental")
@CrossOrigin(origins = "http://localhost:3000")
public class RentalController {

    @Autowired
    private RentalRepository rentalRepo;

    @Autowired
    private EquipmentRepository equipmentRepo;

    @PostMapping
    public Rental bookRental(@RequestBody Rental rental) {
        Equipment eq = equipmentRepo.findById(rental.getEquipmentId()).orElse(null);
        if (eq != null) {
            // Price calculation
            double total = (eq.getDailyRent() * rental.getDays()) + eq.getDeposit();
            rental.setTotalAmount(total);
            
            // Toggle Availability Status to False
            eq.setAvailable(false);
            equipmentRepo.save(eq);
        }
        return rentalRepo.save(rental);
    }

    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalRepo.findAll();
    }

    @DeleteMapping("/{id}")
    public String cancelRental(@PathVariable Long id) {
        Rental rental = rentalRepo.findById(id).orElse(null);
        if (rental != null) {
            // Make Equipment Available again on cancellation
            Equipment eq = equipmentRepo.findById(rental.getEquipmentId()).orElse(null);
            if (eq != null) {
                eq.setAvailable(true);
                equipmentRepo.save(eq);
            }
            rentalRepo.deleteById(id);
        }
        return "Booking Cancelled Successfully!";
    }
}