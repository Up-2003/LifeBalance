package com.balance.model.repo;

import com.balance.dto.admin.MemberSearch;
import com.balance.dto.admin.MonthlyRegistrationDto;
import com.balance.model.entity.Account;
import com.balance.model.entity.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findOneByEmail(
            String email
    );


    boolean existsByEmail(
            String email
    );

    Optional<Account> findByEmail(String name);

    long countByRole(Role role);


    long countByActiveTrue();


    long countByDisabledTrue();


    @Query("""
        SELECT COUNT(a)
        FROM Account a
        WHERE a.registeredAt BETWEEN :start AND :end
    """)
    long countRegisteredBetween(
            LocalDateTime start,
            LocalDateTime end
    );
    @Query("""
SELECT 
MONTH(a.registeredAt),
COUNT(a)
FROM Account a
WHERE YEAR(a.registeredAt)=:month
GROUP BY MONTH(a.registeredAt)
ORDER BY MONTH(a.registeredAt)
""")

    List<Object[]> findMonthlyRegistration(YearMonth month);

    @Query("""
SELECT 
a.role,
COUNT(a)
FROM Account a
GROUP BY a.role
""")
    List<Object[]> findRoleStatistics();

    @Query("""
        SELECT a
        FROM Account a
        WHERE a.role = com.balance.model.entity.enums.Role.MEMBER
        AND (
            :keyword IS NULL 
            OR LOWER(a.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(a.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        AND (
            :active IS NULL 
            OR a.active = :active
        )
    """)
    Page<Account> searchMembers(
            @Param("keyword") String keyword,
            @Param("active") Boolean active,
            Pageable pageable
    );
    @Query(value = """
    SELECT 
        YEAR(a.registered_at),
        MONTH(a.registered_at),
        COUNT(a.id)
    FROM accounts a
    WHERE a.registered_at IS NOT NULL
    GROUP BY YEAR(a.registered_at), MONTH(a.registered_at)
    ORDER BY YEAR(a.registered_at), MONTH(a.registered_at)
    """,
            nativeQuery = true)
    List<Object[]> findMonthlyRegistration();
    @Query(value = """
    SELECT 
        YEAR(a.registered_at),
        MONTH(a.registered_at),
        COUNT(a.id)
    FROM accounts a
    WHERE YEAR(a.registered_at) = :year
      AND MONTH(a.registered_at) = :month
    GROUP BY YEAR(a.registered_at), MONTH(a.registered_at)
    """,
            nativeQuery = true)
    List<Object[]> findMonthlyRegistration(
            @Param("year") int year,
            @Param("month") int month
    );
   }
