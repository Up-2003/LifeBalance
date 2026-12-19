package com.balance.model.service;


import com.balance.dto.budget.BudgetRequest;
import com.balance.dto.budget.BudgetResponse;
import jakarta.validation.Valid;
import com.balance.dto.budget.BudgetSummaryResponse;


import java.util.List;


public interface BudgetService {


    BudgetResponse create(
            BudgetRequest request
    );


    List<BudgetResponse> findAll();

    BudgetResponse findById(Long id);

    BudgetResponse update(Long id, @Valid BudgetRequest request);

    void delete(Long id);

   List <BudgetResponse> currentBudget();

    BudgetSummaryResponse summary();
}