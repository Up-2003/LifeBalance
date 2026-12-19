package com.balance.model.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "otp_history")
public class OtpHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Operation operation;

    @Column(nullable = false)
    private String otp;

    private LocalDateTime sendAt;

    @Column(nullable = false)
    private LocalDateTime expiredAt;

    @Column(nullable = true)
    private LocalDateTime lockedAt;

    @Column(nullable = false)
    private int send=0;
    private boolean verified = false;

    private int attempt = 0;

    private boolean used = false;

    public enum Operation {
        SignUp, ChangePass, RecoverPass
    }

}
