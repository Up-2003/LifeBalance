package com.balance.model.repo;

import com.balance.model.entity.Category;
import com.balance.model.entity.Category.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface CategoryRepository
        extends JpaRepository<Category, Long> {


    List<Category> findByAccountIdOrderByCreatedAtDesc(Long accountId);

    Optional<Category> findByAccountIdAndNameAndType(
            Long accountId,
            String name,
            CategoryType type
    );

    Optional<Category> findByIdAndAccountId(
            Long id,
            Long accountId);

    List<Category> findByIdAndAccountIdOrderByCreatedAtDesc(
            Long id,
            Long accountId
    );
}