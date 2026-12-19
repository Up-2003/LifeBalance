package com.balance.dto.budget;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.YearMonth;


@Getter
@Setter
public class BudgetRequest {


    @NotBlank(message = "Budget name is required")
    private String name;


    @NotNull(message = "Limit amount is required")
    @DecimalMin(
            value = "0.0",
            inclusive = false,
            message = "Limit amount must be greater than 0"
    )
    private BigDecimal limitAmount;




    @NotNull(message = "Month is required")
    private YearMonth month;


    @NotNull
    private Long categoryId;
}
