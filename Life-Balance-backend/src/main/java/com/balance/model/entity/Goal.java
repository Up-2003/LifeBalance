package com.balance.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "goals"
)
@Getter
@Setter
public class Goal {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal targetAmount;


    @Column(
            nullable = false,
            precision = 12,
            scale = 2
    )
    private BigDecimal currentAmount = BigDecimal.ZERO;


    private LocalDate targetDate;


    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "account_id",
            nullable = false
    )
    private Account account;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;




    public enum Status {

        ACTIVE,

        COMPLETED,

        CANCELLED
    }
}