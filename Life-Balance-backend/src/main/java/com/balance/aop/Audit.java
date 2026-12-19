package com.balance.aop;

import com.balance.model.entity.enums.AuditAction;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Audit {

    AuditAction action();

    String entity();

    String description();

    String entityId() default "";

}