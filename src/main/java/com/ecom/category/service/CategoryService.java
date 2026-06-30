package com.ecom.category.service;


import com.ecom.category.dto.CategoryResponse;
import com.ecom.category.entity.Category;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(Category category);

    List<CategoryResponse> getAllCategory();

    CategoryResponse updateCategory(Long categoryId, Category updateCategory);

    CategoryResponse getCategoryById(Long categoryId);




}
