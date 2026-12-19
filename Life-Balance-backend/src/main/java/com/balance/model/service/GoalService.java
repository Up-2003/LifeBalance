package com.balance.model.service;


import com.balance.dto.goal.GoalRequest;
import com.balance.dto.goal.GoalResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;


public interface GoalService {


    GoalResponse create(
            GoalRequest request
    );


    List<GoalResponse> findAll();


    GoalResponse findById(Long id);

    GoalResponse update(Long id, @Valid GoalRequest request);

    void delete(Long id);

    GoalResponse addAmount(Long goalId, @NotNull(message = "Amount required") @DecimalMin(
            value = "0.01",
            message = "Amount must be greater than zero"
    ) BigDecimal amount);
}