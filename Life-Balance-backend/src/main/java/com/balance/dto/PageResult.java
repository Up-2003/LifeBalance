package com.balance.dto;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

public record PageResult<T>(

        List<T> contents,
        int currentPage,
        int totalPages,
        long totalElements,
        int pageSize

) {

    public static <E, D> PageResult<D> from(
            Page<E> page,
            Function<E, D> mapper) {

        return new PageResult<>(

                page.getContent()
                        .stream()
                        .map(mapper)
                        .toList(),

                page.getNumber(),

                page.getTotalPages(),

                page.getTotalElements(),

                page.getSize()
        );
    }

}