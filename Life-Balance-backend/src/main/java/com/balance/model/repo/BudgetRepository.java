package com.balance.model.repo;

import com.balance.model.entity.Budget;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository
        extends JpaRepository<Budget, Long> {


    List<Budget> findByAccountId(Long accountId);



    Optional<Budget> findByIdAndAccountId(
            Long id,
            Long accountId
    );


    boolean existsByAccountIdAndCategoryIdAndMonth(
            Long accountId,
            Long categoryId,
            YearMonth month
    );



    Optional<Budget> findByAccountIdAndCategoryIdAndMonth(
            Long accountId,
            Long categoryId,
            YearMonth month
    );



    List<Budget> findByAccountIdAndMonth(
            Long accountId,
            YearMonth month
    );



    @Query("""
        SELECT SUM(b.limitAmount)
        FROM Budget b
        WHERE b.account.id = :accountId
    """)
    BigDecimal sumBudgetByAccountId(
            Long accountId
    );

    boolean existsByAccountIdAndCategoryIdAndMonthAndIdNot(Long userId, @NotNull Long categoryId, @NotNull(message = "Month is required") YearMonth month, Long id);
}
