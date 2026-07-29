package com.techrent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.techrent.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}