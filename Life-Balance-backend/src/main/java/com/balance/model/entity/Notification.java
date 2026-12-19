package com.balance.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
public class Notification {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String title;


    @Column(nullable = false)
    private String message;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;


    @Column(name = "is_read", nullable = false)
    private boolean read = false;


    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "account_id",
            nullable = false
    )
    private Account account;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }


    public enum NotificationType {

        BUDGET_ALERT,

        GOAL_ALERT,

        TRANSACTION_ALERT,

        SYSTEM
    }
}