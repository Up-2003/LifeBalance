package com.balance.model.service.impl;

import com.balance.dto.admin.AuditLogResponse;
import com.balance.model.entity.Account;
import com.balance.model.entity.AuditLog;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.AccountRepository;
import com.balance.model.repo.AuditLogRepository;
import com.balance.model.service.AuditService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl
        implements AuditService {

    private final AuditLogRepository auditRepository;

    private final AccountRepository accountRepository;

    @Override
    @Transactional
    public void logAction(

            Long accountId,

            AuditAction action,

            String entity,

            String description

    ) {

        Account account = null;

        if(accountId != null){

            account =
                    accountRepository
                            .findById(accountId)
                            .orElse(null);

        }

        AuditLog log =
                new AuditLog();

        log.setAccount(account);
        System.out.println("Audit action = " + action);

        log.setAction(action);

        log.setEntityName(entity);


        log.setDescription(description);


        auditRepository.save(log);

    }


    @Override
    public Page<AuditLogResponse> getAllLogs(
            int page,
            int size
    ){


        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                        "createdAt"
                                )
                                .descending()
                );


        return auditRepository
                .findAllByOrderByCreatedAtDesc(pageable)

                .map(this::map);


    }



    private AuditLogResponse map(
            AuditLog log
    ){

        return AuditLogResponse.builder()

                .id(log.getId())

                .accountId(
                        log.getAccount()
                                .getId()
                )

                .name(
                        log.getAccount()
                                .getEmail()
                )

                .action(
                        log.getAction()
                )

                .entityName(
                        log.getEntityName()
                )

                .description(
                        log.getDescription()
                )



                .createdAt(
                        log.getCreatedAt()
                )

                .build();

    }

}