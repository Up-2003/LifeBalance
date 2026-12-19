package com.balance.model.entity;

import com.balance.model.AbstractEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "ledger")
@EqualsAndHashCode(callSuper = true)
public class Ledger extends AbstractEntity {


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    @Column(nullable = false)
    private String name;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private Account owner;

    private String description;

    @OneToMany(mappedBy = "ledger", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<LedgerEntry> entries = new ArrayList<>();

    public enum Type {
        CREDIT,
        DEBIT
    }
}
