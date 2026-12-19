package com.balance.dto.budget;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class BudgetSummaryResponse {
    private BigDecimal totalBudget;

    private BigDecimal totalSpent;

    private BigDecimal remaining;

    private Double percentageUsed;
}
