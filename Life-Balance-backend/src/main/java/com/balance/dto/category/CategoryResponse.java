package com.balance.dto.category;


import com.balance.model.entity.Category.CategoryType;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class CategoryResponse {


    private Long id;


    private String name;


    private String icon;


    private String color;


    private CategoryType type;


    private Long accountId;


}