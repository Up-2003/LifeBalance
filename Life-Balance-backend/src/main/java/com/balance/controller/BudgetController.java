package com.balance.controller;


import com.balance.dto.budget.BudgetRequest;
import com.balance.dto.budget.BudgetResponse;
import com.balance.dto.budget.BudgetSummaryResponse;
import com.balance.model.service.BudgetService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/member/budgets")
@RequiredArgsConstructor
public class BudgetController {


    private final BudgetService budgetService;

    @PostMapping
    public BudgetResponse create(
            @Valid @RequestBody BudgetRequest request
    ){

        return budgetService.create(request);

    }

    @GetMapping
    public List<BudgetResponse> findAll(){

        return budgetService.findAll();
    }
    @GetMapping("/{id}")
    public BudgetResponse findById(
            @PathVariable Long id) {

        return budgetService.findById(id);
    }
    @PutMapping("/{id}")
    public BudgetResponse update(
            @PathVariable Long id,
            @Valid @RequestBody BudgetRequest request) {

        return budgetService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id) {

        budgetService.delete(id);
    }

    @GetMapping("/current")
    public List<BudgetResponse> currentBudget() {

        return budgetService.currentBudget();
    }

    @GetMapping("/summary")
    public BudgetSummaryResponse summary() {

        return budgetService.summary();
    }



}