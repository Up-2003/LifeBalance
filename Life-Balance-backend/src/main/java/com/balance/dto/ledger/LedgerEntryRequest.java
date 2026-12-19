package com.balance.dto.ledger;


import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


@Data
public class LedgerEntryRequest {


    @NotBlank
    private String particular;


    @NotNull
    private BigDecimal amount;


    private Long categoryId;

}