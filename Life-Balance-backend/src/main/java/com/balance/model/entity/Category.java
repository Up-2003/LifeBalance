package com.balance.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "categories"

)
@Getter
@Setter
public class Category {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    private String icon;


    private String color;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoryType type;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "account_id",
            nullable = false
    )
    private Account account;

    @OneToMany(
            mappedBy = "category"
    )
    private List<Budget> budgets = new ArrayList<>();

    @CreatedDate
    private LocalDateTime createdAt;
    public enum CategoryType {

        INCOME,

        EXPENSE,
        SAVING
    }
}