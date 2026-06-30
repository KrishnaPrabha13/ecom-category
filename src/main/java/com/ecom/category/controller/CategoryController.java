package com.ecom.category.controller;

import com.ecom.category.dto.CategoryResponse;
import com.ecom.category.entity.Category;
import com.ecom.category.repo.CategoryRepo;
import com.ecom.category.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryRepo categoryRepo;

    @PostMapping("/createCategory")
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody Category category) {
        CategoryResponse categoryResponse = categoryService.createCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponse);
    }

    @GetMapping("/getAllCategory")
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        List<CategoryResponse> categoryResponsesList = categoryService.getAllCategory();
        return ResponseEntity.status(HttpStatus.OK).body(categoryResponsesList);
    }

    @PutMapping("UpdateCategory/{categoryId}")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long categoryId, @RequestBody Category category) {
        CategoryResponse categoryResponse = categoryService.updateCategory(categoryId,category);
        return ResponseEntity.status(HttpStatus.OK).body(categoryResponse);
    }

    @GetMapping("/getCategoryById/{categoryId}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long categoryId) {
        CategoryResponse categoryResponse = categoryService.getCategoryById(categoryId);
        return ResponseEntity.ok(categoryResponse);
    }
}

