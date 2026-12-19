package com.balance.controller;


import com.balance.dto.category.CategoryRequest;
import com.balance.dto.category.CategoryResponse;
import com.balance.model.service.CategoryService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/member/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService service;

    @PostMapping
    public CategoryResponse create(
            @Valid @RequestBody CategoryRequest request){

        return service.create(request);

    }


    @GetMapping
    public List<CategoryResponse> findAll(){

        return service.findAll();

    }
    @GetMapping("/{id}")
    public CategoryResponse findById(
            @PathVariable Long id){

        return service.findById(id);
    }


    @PutMapping("/{id}")
    public CategoryResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request){

        return service.update(id, request);
    }



    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

}