package com.balance.dto.ledger;


import com.balance.model.entity.Ledger.Type;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;


@Data
public class LedgerRequest {


    @NotBlank(message = "Ledger name is required")
    private String name;


    @NotNull(message = "Ledger type is required")
    private Type type;


    private String description;

}