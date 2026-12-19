package com.balance.dto.transaction;

import com.balance.model.entity.Transaction.TransactionType;
import com.balance.model.entity.enums.PaymentMethod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class TransactionRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;

    @NotNull
    private TransactionType type;

    @NotNull
    private LocalDate transactionDate;

    @NotNull
    private Long ledgerId;

    @NotNull
    private Long categoryId;
    @NotNull
    private PaymentMethod paymentMethod;

}