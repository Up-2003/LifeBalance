package com.balance.dto.category;


import com.balance.model.entity.Category.CategoryType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;


@Data
public class CategoryRequest {


    @NotBlank
    private String name;


    private String icon;


    private String color;


    @NotNull
    private CategoryType type;


}