package com.balance.dto.goal;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
public class GoalRequest {


    @NotBlank(message = "Goal name required")
    private String name;



    @NotNull(message = "Target amount required")
    @DecimalMin(
            value = "0.01",
            message = "Amount must be greater than zero"
    )
    private BigDecimal targetAmount;


    private LocalDate targetDate;


}