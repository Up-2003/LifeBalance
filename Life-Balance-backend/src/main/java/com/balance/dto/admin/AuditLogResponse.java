package com.balance.dto.admin;

import com.balance.model.entity.enums.AuditAction;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class AuditLogResponse {


    private Long id;


    private Long accountId;


    private String name;


    private AuditAction action;


    private String entityName;


    private String description;


    private LocalDateTime createdAt;

}