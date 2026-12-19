package com.balance.dto.goal;


import com.balance.model.entity.Goal.Status;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@Builder
public class GoalResponse {


    private Long id;


    private String name;


    private BigDecimal targetAmount;


    private BigDecimal currentAmount;


    private BigDecimal remainingAmount;


    private LocalDate targetDate;


    private Status status;



    private Long accountId;

}