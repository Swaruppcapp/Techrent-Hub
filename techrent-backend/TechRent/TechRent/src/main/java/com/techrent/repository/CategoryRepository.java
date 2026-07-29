package com.techrent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.techrent.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}