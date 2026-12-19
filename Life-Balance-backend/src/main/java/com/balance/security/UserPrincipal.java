package com.balance.security;


import com.balance.model.entity.Account;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


@Getter
public class UserPrincipal implements UserDetails {


    private final Account account;


    public UserPrincipal(Account account) {
        this.account = account;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + account.getRole().name()
                )
        );
    }


    @Override
    public String getUsername() {
        return account.getEmail();
    }


    @Override
    public String getPassword() {
        return account.getPassword();
    }


    @Override
    public boolean isEnabled() {
        return account.isActive();
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }


    @Override
    public boolean isAccountNonLocked() {
        return !account.isDisabled();
    }


    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
}