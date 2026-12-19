package com.balance.model.service.impl;


import com.balance.dto.anonymous.input.SignUpForm;
import com.balance.model.entity.Account;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.entity.enums.Role;
import com.balance.model.repo.AccountRepository;
import com.balance.model.service.AuditService;
import com.balance.model.service.SignUpService;
import com.balance.utils.exceptions.BusinessException;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class SignUpServiceImpl implements SignUpService {


    private final AccountRepository accountRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuditService auditService;



    @Override
    @Transactional
    public Account request(SignUpForm form) {


        if(accountRepository.existsByEmail(form.email())) {

            throw new BusinessException(
                    "Email already exists."
            );
        }



        Account account = new Account();


        account.setName(
                form.name()
        );


        account.setEmail(
                form.email()
        );


        account.setPassword(
                passwordEncoder.encode(
                        form.password()
                )
        );


        account.setRole(
                Role.MEMBER
        );


        account.setActive(true);


        account.setDisabled(false);



        Account saved =
                accountRepository.save(account);



        // Manual audit because signup has no authentication
        auditService.logAction(

                saved.getId(),

                AuditAction.SIGN_UP,

                "Account",

                "New account registered"

        );



        return saved;

    }

}