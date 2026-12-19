package com.balance.controller;

import com.balance.dto.transaction.TransactionRequest;
import com.balance.dto.transaction.TransactionResponse;
import com.balance.model.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/member/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping
    public TransactionResponse create(
            @Valid @RequestBody TransactionRequest request){

        return service.create(request);
    }

    @GetMapping
    public List<TransactionResponse> findAll(){

        return service.findAll();
    }

    @GetMapping("/{id}")
    public TransactionResponse findById(
            @PathVariable Long id){

        return service.findById(id);
    }

    @PutMapping("/{id}")
    public TransactionResponse update(
            @PathVariable Long id,
            @Valid @RequestBody TransactionRequest request){

        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

}