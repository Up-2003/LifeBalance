package com.balance.model.service;

import com.balance.dto.transaction.TransactionRequest;
import com.balance.dto.transaction.TransactionResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface TransactionService {
    TransactionResponse create(@Valid TransactionRequest request);

    List<TransactionResponse> findAll();

    TransactionResponse findById(Long id);

    TransactionResponse update(Long id, @Valid TransactionRequest request);

    void delete(Long id);
}
