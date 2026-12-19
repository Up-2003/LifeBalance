package com.balance.model.service.impl;


import com.balance.aop.Audit;
import com.balance.dto.ledger.*;

import com.balance.model.entity.*;

import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.*;

import com.balance.security.SecurityUtils;
import com.balance.model.service.LedgerService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class LedgerServiceImpl
        implements LedgerService {


    private final LedgerRepository ledgerRepository;

    private final LedgerEntryRepository entryRepository;

    private final AccountRepository accountRepository;



    @Override
    @Audit(
            action = AuditAction.CREATE,
            entity="Ledger",
            description = "Ledger created"
    )
    public LedgerResponse create(
            LedgerRequest request){


        Long accountId =
                SecurityUtils.getCurrentUserId();



        Account account =
                accountRepository
                        .findById(accountId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Account not found"
                                )
                        );



        Ledger ledger = new Ledger();


        ledger.setName(
                request.getName()
        );


        ledger.setType(
                request.getType()
        );


        ledger.setDescription(
                request.getDescription()
        );


        ledger.setOwner(account);



        Ledger saved =
                ledgerRepository.save(ledger);



        return LedgerResponse.builder()

                .id(saved.getId())

                .name(saved.getName())

                .type(saved.getType())

                .description(saved.getDescription())

                .accountId(accountId)

                .build();

    }





    @Override
    public List<LedgerResponse> findAll(){


        Long accountId =
                SecurityUtils.getCurrentUserId();



        return ledgerRepository
                .findByOwnerId(accountId)

                .stream()

                .map(ledger ->
                        LedgerResponse.builder()

                                .id(ledger.getId())

                                .name(ledger.getName())

                                .type(ledger.getType())

                                .description(
                                        ledger.getDescription()
                                )

                                .accountId(
                                        ledger.getOwner().getId()
                                )

                                .build()

                )

                .toList();

    }





    @Override
    public LedgerEntryResponse addEntry(
            Long ledgerId,
            LedgerEntryRequest request){



        Long accountId =
                SecurityUtils.getCurrentUserId();



        Ledger ledger =
                ledgerRepository
                        .findById(ledgerId)

                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Ledger not found"
                                )
                        );



        // Security check
        if(!ledger.getOwner()
                .getId()
                .equals(accountId)){

            throw new RuntimeException(
                    "You cannot access this ledger"
            );

        }




        BigDecimal lastBalance =
                ledger.getEntries()
                        .stream()

                        .map(LedgerEntry::getAmount)

                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );




        LedgerEntry entry =
                new LedgerEntry();


        entry.setLedger(ledger);



        entry.setParticular(
                request.getParticular()
        );

        entry.setAmount(
                request.getAmount()
        );

        entry.setLastBalance(
                lastBalance.add(request.getAmount()
                )
        );



        entry.setCreatedAt(Instant.now());



        LedgerEntry saved =
                entryRepository.save(entry);



        return LedgerEntryResponse.builder()

                .id(saved.getId())

                .particular(
                        saved.getParticular()
                )


                .amount(
                        saved.getAmount()
                )


                .lastBalance(
                        saved.getLastBalance()
                )


                .createdAt(
                        saved.getCreatedAt()
                )


                .ledgerId(
                        ledgerId
                )


                .categoryId(
                        request.getCategoryId()
                )


                .build();

    }

    @Override
    public LedgerResponse findById(Long id) {


        Long accountId =
                SecurityUtils.getCurrentUserId();



        Ledger ledger =
                ledgerRepository
                        .findByIdAndOwnerId(
                                id,
                                accountId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Ledger not found"
                                )
                        );



        return LedgerResponse.builder()

                .id(ledger.getId())

                .name(ledger.getName())

                .type(ledger.getType())

                .description(
                        ledger.getDescription()
                )

                .accountId(
                        ledger.getOwner().getId()
                )

                .build();

    }
    @Override
    @Audit(
            action = AuditAction.UPDATE,
            entity="Ledger",
            description="Ledger updated"
    )
    public LedgerResponse update(
            Long id,
            LedgerRequest request) {


        Long accountId =
                SecurityUtils.getCurrentUserId();



        Ledger ledger =
                ledgerRepository
                        .findByIdAndOwnerId(
                                id,
                                accountId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Ledger not found"
                                )
                        );



        ledger.setName(
                request.getName()
        );


        ledger.setType(
                request.getType()
        );


        ledger.setDescription(
                request.getDescription()
        );



        Ledger updated =
                ledgerRepository.save(ledger);



        return LedgerResponse.builder()

                .id(updated.getId())

                .name(updated.getName())

                .type(updated.getType())

                .description(
                        updated.getDescription()
                )

                .accountId(
                        accountId
                )

                .build();

    }

    @Override
    @Transactional
    @Audit(
            action = AuditAction.DELETE,
            entity="Ledger",
            description="Ledger deleted"
    )
    public void delete(Long id) {


        Long accountId =
                SecurityUtils.getCurrentUserId();



        Ledger ledger =
                ledgerRepository
                        .findByIdAndOwnerId(
                                id,
                                accountId
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Ledger not found"
                                )
                        );


        ledgerRepository.delete(ledger);

    }

}