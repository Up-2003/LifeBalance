package com.balance.model.entity;

import com.balance.model.converter.YearMonthConverter;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.YearMonth;

@Entity
@Table(
        name = "budgets" ,
        uniqueConstraints = {
@UniqueConstraint(
        name = "uk_budget_account_category_month",
        columnNames = {
                "account_id",
                "category_id",
                "month"
        }
)
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Budget {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal limitAmount;


    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal spentAmount = BigDecimal.ZERO;


    @Column(nullable = false)
    @Convert(converter = YearMonthConverter.class)
    private YearMonth month;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "account_id",
            nullable = false
    )
    private Account account;
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name="category_id",
            nullable=false
    )
    private Category category;

}