package com.ecom.category.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class CategoryResponse {

    private Long categoryId;

    private String categoryName;
}
