package com.balance.security;


import com.balance.model.repo.AccountRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AppUserDetailsService
        implements UserDetailsService {


    private final AccountRepository accountRepository;


    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {


        return accountRepository.findOneByEmail(email)

                .map(UserPrincipal::new)

                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Account not found: " + email
                        )
                );
    }
}