package com.balance.mapper;

import com.balance.dto.transaction.TransactionResponse;
import com.balance.model.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionResponse toResponse(Transaction transaction) {

        return TransactionResponse.builder()
                .id(transaction.getId())
                .title(transaction.getTitle())
                .description(transaction.getDescription())
                .amount(transaction.getAmount())
                .type(transaction.getType())
                .paymentMethod(transaction.getPaymentMethod())
                .transactionDate(transaction.getTransactionDate())
                .accountId(transaction.getAccount().getId())
                .ledgerId(transaction.getLedger().getId())
                .categoryId(transaction.getCategory().getId())
                .build();
    }

}