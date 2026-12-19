package com.balance.model.service;

import com.balance.dto.admin.AuditLogResponse;
import com.balance.model.entity.enums.AuditAction;
import org.springframework.data.domain.Page;

public interface AuditService {

    void logAction(

            Long accountId,

            AuditAction action,

            String entity,

            String description
    );

    Page<AuditLogResponse> getAllLogs(int page, int size);
}