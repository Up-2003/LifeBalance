package com.balance.controller;


import com.balance.dto.goal.GoalAmountRequest;
import com.balance.dto.goal.GoalRequest;
import com.balance.dto.goal.GoalResponse;
import com.balance.model.service.GoalService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/member/goals")
@RequiredArgsConstructor
public class GoalController {


    private final GoalService goalService;



    @PostMapping
    public GoalResponse create(
            @Valid @RequestBody GoalRequest request){

        return goalService.create(request);
    }



    @GetMapping
    public List<GoalResponse> findAll(){

        return goalService.findAll();
    }



    @GetMapping("/{id}")
    public GoalResponse findById(
            @PathVariable Long id){

        return goalService.findById(id);
    }

    @PostMapping("/{goalId}")
    public GoalResponse addAmount(
            @PathVariable Long goalId,
            @Valid @RequestBody GoalAmountRequest request
    ){

        return goalService.addAmount(
                goalId,
                request.getAmount()
        );
    }

    @PutMapping("/{id}")
    public GoalResponse update(
            @PathVariable Long id,
            @Valid @RequestBody GoalRequest request){

        return goalService.update(id, request);
    }



    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        goalService.delete(id);
    }

}