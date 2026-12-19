package com.balance.model.service.impl;


import com.balance.aop.Audit;
import com.balance.dto.category.CategoryRequest;
import com.balance.dto.category.CategoryResponse;
import com.balance.mapper.CategoryMapper;
import com.balance.model.entity.Account;
import com.balance.model.entity.Category;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.AccountRepository;
import com.balance.model.repo.CategoryRepository;
import com.balance.security.SecurityUtils;
import com.balance.model.service.CategoryService;

import com.balance.utils.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CategoryServiceImpl
        implements CategoryService {


    private final CategoryRepository categoryRepository;

    private final AccountRepository accountRepository;

    private final CategoryMapper mapper;



    @Override
    @Audit(
            action = AuditAction.CREATE,
            entity="Category",
            description = "Category created"
    )
    public CategoryResponse create(
            CategoryRequest request) {


        Long accountId =
                SecurityUtils.getCurrentUserId();



        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Account not found"
                                )
                        );



        boolean exists =
                categoryRepository
                        .findByAccountIdAndNameAndType(
                                accountId,
                                request.getName(),
                                request.getType()
                        )
                        .isPresent();



        if(exists){

            throw new RuntimeException(
                    "Category already exists"
            );

        }



        Category category = new Category();


        category.setName(
                request.getName()
        );


        category.setIcon(
                request.getIcon()
        );


        category.setColor(
                request.getColor()
        );


        category.setType(
                request.getType()
        );


        category.setAccount(
                account
        );



        Category saved =
                categoryRepository.save(category);



        return mapper.toResponse(saved);

    }


    @Override
    public List<CategoryResponse> findAll(){


        Long accountId =
                SecurityUtils.getCurrentUserId();



        return categoryRepository
                .findByAccountIdOrderByCreatedAtDesc(accountId)
                .stream()
                .map(mapper::toResponse)
                .toList();

    }

    @Override
    public CategoryResponse findById(Long id){


        Long userId =
                SecurityUtils.getCurrentUserId();



        Category category =
                categoryRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Category not found"));



        return mapper.toResponse(category);

    }


    @Override
    @Transactional
    @Audit(
            action = AuditAction.UPDATE,
            entity = "Category",
            description = "Category updated"
    )
    public CategoryResponse update(
            Long id,
            CategoryRequest request){



        Long userId =
                SecurityUtils.getCurrentUserId();



        Category category =
                categoryRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Category not found"));



        category.setName(
                request.getName()
        );


        category.setIcon(
                request.getIcon()
        );


        category.setColor(
                request.getColor()
        );


        category.setType(
                request.getType()
        );



        Category updated =
                categoryRepository.save(category);



        return mapper.toResponse(updated);

    }

    @Override
    @Transactional
    @Audit(
            action = AuditAction.DELETE,
            entity = "Category",
            description = "Category deleted"
    )
    public void delete(Long id){



        Long userId =
                SecurityUtils.getCurrentUserId();



        Category category =
                categoryRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Category not found"));



        categoryRepository.delete(category);

    }

}