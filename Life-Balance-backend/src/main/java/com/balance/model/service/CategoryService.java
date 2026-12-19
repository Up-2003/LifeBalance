package com.balance.model.service;


import com.balance.dto.category.CategoryRequest;
import com.balance.dto.category.CategoryResponse;
import jakarta.validation.Valid;

import java.util.List;


public interface CategoryService {


    CategoryResponse create(
            CategoryRequest request
    );


    List<CategoryResponse> findAll();


    CategoryResponse findById(Long id);

    CategoryResponse update(Long id, @Valid CategoryRequest request);

    void delete(Long id);
}