package com.balance.mapper;

import com.balance.dto.LedgerEntryDto;
import com.balance.model.entity.LedgerEntry;
import org.springframework.stereotype.Component;

@Component

public class LedgerEntryMapper {
    public LedgerEntryDto toDto(LedgerEntry entry) {

        return LedgerEntryDto.builder()
                .id(entry.getId())
                .amount(entry.getAmount())
                .particular(entry.getParticular())
                .amount(entry.getAmount())
                .lastBalance(entry.getLastBalance())
                .build();


    }


}
