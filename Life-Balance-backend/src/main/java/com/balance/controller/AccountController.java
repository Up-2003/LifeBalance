package com.balance.controller;

import com.balance.dto.account.AccountResponseDto;
import com.balance.mapper.AccountMapper;
import com.balance.model.entity.Account;
import com.balance.model.service.AccountService;

import com.balance.dto.account.ChangePasswordForm;
import com.balance.dto.account.UpdateAccountForm;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import com.balance.security.UserPrincipal;

import java.util.List;


@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {


    private final AccountService accountService;
    private final AccountMapper accountMapper;



    /**
     * Get current login user profile
     */
    @GetMapping("/me")
    public AccountResponseDto profile(
            @AuthenticationPrincipal UserPrincipal principal
    ){

        Account account =
                accountService.findByEmail(
                        principal.getUsername()
                );


        return accountMapper.toDto(account);

    }
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<AccountResponseDto> findAll(){

        return accountService.findAll()
                .stream()
                .map(accountMapper::toDto)
                .toList();

    }

    /**
     * Get account by id
     * ADMIN only
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Account findById(
            @PathVariable Long id
    ){

        return accountService.findById(id);

    }
    /**
     * Update current user profile
     */
    @PutMapping("/me")
    public Account update(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody UpdateAccountForm form
    ){


        Account account =
                accountService.findByEmail(
                        principal.getUsername()
                );


        account.setName(
                form.name()
        );


        account.setEmail(
                form.email()
        );


        return accountService.update(account);

    }

    /**
     * Change password
     */
    @PutMapping("/me/password")
    public void changePassword(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody ChangePasswordForm form
    ){


        Account account =
                accountService.findByEmail(
                        principal.getUsername()
                );


        accountService.changePassword(
                account.getId(),
                form.password()
        );

    }

    /**
     * Admin get all accounts
     */


    /**
     * Admin disable account
     */
    @PutMapping("/{id}/disable")
    @PreAuthorize("hasRole('ADMIN')")
    public void disable(
            @PathVariable Long id
    ){

        accountService.disable(id);

    }

    /**
     * Admin activate account
     */
    @PutMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public void activate(
            @PathVariable Long id
    ){

        accountService.activate(id);

    }

}
