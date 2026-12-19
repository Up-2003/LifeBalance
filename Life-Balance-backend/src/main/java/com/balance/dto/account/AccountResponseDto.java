package com.balance.dto.account;

import com.balance.dto.LedgerDto;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class AccountResponseDto {

    private Long id;

    private String name;

    private List<LedgerDto> ledgers;
}
