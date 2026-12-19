package com.balance.dto.ledger;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;


@Data
@Builder
public class LedgerEntryResponse {


    private Long id;


    private String particular;


    private BigDecimal amount;


    private BigDecimal lastBalance;


    private Instant createdAt;


    private Long ledgerId;


    private Long categoryId;

}