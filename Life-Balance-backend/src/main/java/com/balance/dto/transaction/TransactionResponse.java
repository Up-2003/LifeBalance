package com.balance.dto.transaction;

import com.balance.model.entity.Transaction.TransactionType;
import com.balance.model.entity.enums.PaymentMethod;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class TransactionResponse {

    private Long id;

    private String title;

    private String description;

    private BigDecimal amount;

    private TransactionType type;

    private LocalDate transactionDate;

    private Long accountId;

    private Long ledgerId;

    private Long categoryId;
    private PaymentMethod paymentMethod;

}