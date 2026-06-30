package com.ecom.category.service;

import com.ecom.category.dto.CategoryResponse;
import com.ecom.category.entity.Category;
import com.ecom.category.exception.CategoryNotFoundException;
import com.ecom.category.repo.CategoryRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    public static final Logger logger = LoggerFactory.getLogger(CategoryServiceImp.class);

    @Override
    public CategoryResponse createCategory(Category category) {
        logger.info("Create category");

        Category c = new Category();
        c.setCategoryName(category.getCategoryName());  // correct getter

        Category saved = categoryRepo.save(c);

        return new CategoryResponse(saved.getCategoryId(), saved.getCategoryName());
    }


    public List<CategoryResponse> getAllCategory() {
        logger.info("Get all categories");
        return categoryRepo.findAll()
                .stream()
                .map(c -> new CategoryResponse(c.getCategoryId(), c.getCategoryName()))
                .toList();
    }


    public CategoryResponse updateCategory(Long categoryId, Category updateCategory) {
        logger.info("Update category with id: {}", categoryId);

        Category existing = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found - " + categoryId));

        existing.setCategoryName(updateCategory.getCategoryName());

        Category saved = categoryRepo.save(existing);

        return new CategoryResponse(saved.getCategoryId(), saved.getCategoryName());
    }


    public CategoryResponse getCategoryById(Long categoryId) {
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id - " + categoryId));
        return new CategoryResponse(category.getCategoryId(),category.getCategoryName());
    }

}
