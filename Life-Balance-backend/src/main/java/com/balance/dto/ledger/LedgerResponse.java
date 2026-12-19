package com.balance.dto.ledger;


import com.balance.model.entity.Ledger.Type;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class LedgerResponse {


    private Long id;


    private String name;


    private Type type;


    private String description;


    private Long accountId;


}