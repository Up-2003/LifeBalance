package com.balance.mapper;

import com.balance.dto.account.AccountResponseDto;
import com.balance.dto.LedgerDto;
import com.balance.model.entity.Account;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class AccountMapper {


    private final LedgerMapper ledgerMapper;


    public AccountResponseDto toDto(Account account) {

        List<LedgerDto> ledgers =
                account.getLedgers() == null
                        ? List.of()
                        : account.getLedgers()
                        .stream()
                        .map(ledgerMapper::toDto)
                        .toList();

        return AccountResponseDto.builder()
                .id(account.getId())
                .name(account.getName())
                .ledgers(ledgers)
                .build();
    }

}