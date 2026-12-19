package com.balance.model.entity;

import com.balance.model.entity.enums.AuditAction;
import com.balance.model.entity.enums.Provider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Entity
@Table(name="audit_logs")
@Getter
@Setter
public class AuditLog {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name="account_id",
            nullable=false
    )
    private Account account;



    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private AuditAction action;



    private String entityName;


    private String description;


    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    private Provider provider;


    @PrePersist
    public void beforeSave(){

        createdAt =
                LocalDateTime.now(
                        ZoneId.of("Asia/Yangon")
                );
    }


}