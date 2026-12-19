package com.balance.mapper;


import com.balance.dto.category.CategoryResponse;
import com.balance.model.entity.Category;

import org.springframework.stereotype.Component;


@Component
public class CategoryMapper {



    public CategoryResponse toResponse(
            Category category){


        return CategoryResponse.builder()

                .id(category.getId())

                .name(category.getName())

                .icon(category.getIcon())

                .color(category.getColor())

                .type(category.getType())

                .accountId(
                        category.getAccount().getId()
                )

                .build();

    }

}