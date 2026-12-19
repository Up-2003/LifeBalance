package com.balance.model.service;


import com.balance.dto.anonymous.output.AuthResult;
import com.balance.model.entity.Account;
import org.springframework.security.core.Authentication;

import java.util.List;


public interface AccountService {


    /**
     * Find account by email
     */
    Account findByEmail(String email);

    void logout(String token);

    AuthResult signin(Authentication auth);
    /**
     * Register new account
     */
    Account create(Account account);



    /**
     * Find account by id
     */
    Account findById(Long id);



    /**
     * Update account profile
     */
    Account update(Account account);



    /**
     * Change account password
     */
    void changePassword(
            Long accountId,
            String password
    );



    /**
     * Disable account
     */
    void disable(Long id);



    /**
     * Activate account
     */
    void activate(Long id);



    /**
     * Get all accounts
     */
    List<Account> findAll();

    AuthResult refresh(Authentication auth);
}