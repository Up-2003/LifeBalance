package com.balance.model.repo;

import com.balance.model.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    @Query("""
SELECT SUM(t.amount)
FROM Transaction t
WHERE t.account.id = :accountId
AND t.type = 'EXPENSE'
""")
    BigDecimal sumExpenseByAccountId(
            Long accountId
    );
    List<Transaction> findByAccountId(Long accountId);
    Optional<Transaction> findByIdAndAccountId(
            Long id,
            Long accountId
    );
}
