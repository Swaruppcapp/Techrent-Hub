package com.techrent.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.techrent.entity.Category;
import com.techrent.repository.CategoryRepository;

@RestController
@RequestMapping("/api/category")
@CrossOrigin(origins = "http://localhost:3000") // CORS Fix for React
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepo;

    @PostMapping
    public Category saveCategory(@RequestBody Category category) {
        return categoryRepo.save(category);
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }
}