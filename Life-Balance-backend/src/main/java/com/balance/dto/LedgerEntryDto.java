package com.balance.dto;

import com.balance.model.entity.Transaction;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
public class LedgerEntryDto {

    private Long id;

    private String particular;

    private BigDecimal amount;

    private BigDecimal lastBalance;

}
