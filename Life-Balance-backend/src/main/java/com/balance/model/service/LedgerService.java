package com.balance.model.service;


import com.balance.dto.ledger.LedgerEntryRequest;
import com.balance.dto.ledger.LedgerRequest;

import com.balance.dto.ledger.LedgerEntryResponse;
import com.balance.dto.ledger.LedgerResponse;


import java.util.List;


public interface LedgerService {


    LedgerResponse create(
            LedgerRequest request
    );


    List<LedgerResponse> findAll();



    LedgerEntryResponse addEntry(
            Long ledgerId,
            LedgerEntryRequest request
    );

    LedgerResponse findById(Long id);

    LedgerResponse update(Long id, LedgerRequest request);

    void delete(Long id);
}