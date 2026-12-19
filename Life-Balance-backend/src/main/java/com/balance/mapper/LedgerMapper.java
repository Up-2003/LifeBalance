package com.balance.mapper;

import com.balance.dto.LedgerDto;
import com.balance.model.entity.Ledger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LedgerMapper {
    private final LedgerEntryMapper ledgerEntryMapper;


    public LedgerDto toDto(Ledger ledger) {


        return LedgerDto.builder()
                .id(ledger.getId())
                .name(ledger.getName())
                .entries(
                        ledger.getEntries() == null
                                ? List.of()
                                : ledger.getEntries()
                                .stream()
                                .map(ledgerEntryMapper::toDto)
                                .toList()
                )
                .build();
    }
}
