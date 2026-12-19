package com.balance.model.entity;

import com.balance.model.entity.enums.Provider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "social_accounts",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_social_provider_id",
                        columnNames = {
                                "provider",
                                "provider_id"
                        }
                )
        }
)
@Getter
@Setter
public class SocialAccount {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    /**
     * Main Account
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "account_id",
            nullable = false
    )
    private Account account;


    /**
     * GOOGLE / FACEBOOK / TIKTOK / APPLE
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Provider provider;


    /**
     * Provider unique user id
     *
     * Google -> sub
     * Facebook -> user id
     * TikTok -> open_id
     * Apple -> sub
     */
    @Column(
            name = "provider_id",
            nullable = false
    )
    private String providerId;


    /**
     * Social email
     */
    @Column(nullable = true)
    private String email;


    /**
     * Avoid storing access token if not needed
     */
    @Column(length = 1000)
    private String accessToken;


    @Column(length = 1000)
    private String refreshToken;


    @Column(nullable = false)
    private LocalDateTime createdAt;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }



}