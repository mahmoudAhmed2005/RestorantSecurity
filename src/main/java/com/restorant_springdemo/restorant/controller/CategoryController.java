package com.restorant_springdemo.restorant.controller;

import com.restorant_springdemo.restorant.dto.CategoryDto;
import com.restorant_springdemo.restorant.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/categories")
public class CategoryController {

    private CategoryService categoryService;

    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping
    public List<CategoryDto> getAllCategories() {

        return categoryService.getAllCategory();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public CategoryDto saveCategory(
            @Valid @RequestBody CategoryDto categoryDto) {

        return categoryService.saveCategory(categoryDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/list")
    public List<CategoryDto> saveCategoryList(
            @RequestBody List<@Valid CategoryDto> categoryDtos) {

        return categoryService.saveCategoryList(categoryDtos);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping
    public CategoryDto updateCategory(
            @Valid @RequestBody CategoryDto categoryDto) {

        return categoryService.updateCategory(categoryDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/list")
    public List<CategoryDto> updateCategoryList(
            @RequestBody List<@Valid CategoryDto> categoryDtos) {

        return categoryService.updateCategoryList(categoryDtos);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping
    public void deleteCategoryById(@RequestParam Long id) {

        categoryService.deleteCategoryById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/list")
    public void deleteCategoryListByIds(
            @RequestParam List<Long> ids) {

        categoryService.deleteCategoryListByIds(ids);
    }
}