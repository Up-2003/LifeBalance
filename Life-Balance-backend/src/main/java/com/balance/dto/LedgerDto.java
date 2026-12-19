package com.balance.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class LedgerDto {

    private Long id;

    private String name;

    private List<LedgerEntryDto> entries;
}
