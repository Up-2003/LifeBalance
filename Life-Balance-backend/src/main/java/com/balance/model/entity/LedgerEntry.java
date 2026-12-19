package com.balance.model.entity;

import com.balance.model.AbstractEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ledger_entry")
@EqualsAndHashCode(callSuper = false)
public class LedgerEntry extends AbstractEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "ledger_id",
            nullable = false
    )
    @JsonManagedReference
    private Ledger ledger;

    @Column(nullable = false)
    private String particular;

    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal amount;

    @Column(nullable = false)
    private BigDecimal lastBalance;

}