package com.balance.controller;

import com.balance.dto.ledger.LedgerEntryRequest;
import com.balance.dto.ledger.LedgerEntryResponse;
import com.balance.dto.ledger.LedgerRequest;
import com.balance.dto.ledger.LedgerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.balance.model.service.LedgerService;

import java.util.List;

@RestController
@RequestMapping("/api/member/ledgers")
@RequiredArgsConstructor
public class LedgerController {


    private final LedgerService service;


    @PostMapping
    public LedgerResponse create(
            @RequestBody LedgerRequest request){

        return service.create(request);

    }

    @GetMapping
    public List<LedgerResponse> list(){

        return service.findAll();

    }
    @GetMapping("/{id}")
    public LedgerResponse findById(
            @PathVariable Long id){

        return service.findById(id);
    }



    @PutMapping("/{id}")
    public LedgerResponse update(
            @PathVariable Long id,
            @RequestBody LedgerRequest request){

        return service.update(id,request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id){

        service.delete(id);
    }

    @PostMapping("/{ledgerId}/entries")
    public LedgerEntryResponse addEntry(
            @PathVariable Long ledgerId,
            @RequestBody LedgerEntryRequest request){

        return service.addEntry(
                ledgerId,
                request
        );

    }

}
