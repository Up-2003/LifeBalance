package com.balance.dto.budget;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.YearMonth;


@Data
@Builder
public class BudgetResponse {


    private Long id;


    private String name;


    private BigDecimal limitAmount;


    private BigDecimal spentAmount;


    private BigDecimal remainingAmount;


    private YearMonth month;


    private Long accountId;

    private Long categoryId;


}