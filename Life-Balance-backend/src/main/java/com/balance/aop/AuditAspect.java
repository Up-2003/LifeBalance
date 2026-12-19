package com.balance.aop;

import com.balance.model.service.AuditService;
import com.balance.security.SecurityUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;

import org.springframework.stereotype.Component;


@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditAspect {


    private final AuditService auditService;


    @AfterReturning(
            value = "@annotation(com.balance.aop.Audit)",
            returning = "result"
    )
    public void audit(
            JoinPoint joinPoint,
            Object result
    ){


        MethodSignature signature =
                (MethodSignature)
                        joinPoint.getSignature();


        Audit audit =
                signature
                        .getMethod()
                        .getAnnotation(Audit.class);



        Long accountId =
                SecurityUtils.getNullableUserId();



        if(accountId == null){

            log.warn(
                    "Audit skipped because accountId is null"
            );

            return;
        }



        auditService.logAction(

                accountId,

                audit.action(),

                audit.entity(),

                audit.description()
        );


    }

}