package com.balance.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "refresh_tokens")
@Getter
@Setter
public class RefreshToken {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "account_id",
            nullable = false
    )
    private Account account;


    /**
     * Store hashed refresh token
     */
    @Column(
            nullable = false,
            unique = true,
            length = 500
    )
    private String token;


    /**
     * Device information
     */
    private String device;


    private String ipAddress;


    private LocalDateTime createdAt;


    private LocalDateTime expiredAt;


    private boolean revoked = false;


    @PrePersist
    protected void onCreate(){
        createdAt = LocalDateTime.now();
    }
}