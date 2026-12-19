package com.balance.dto.account;

import com.balance.model.entity.Account;
import com.balance.model.entity.enums.Role;

import java.time.LocalDateTime;

public record MemberListItem(

        Long id,
        String name,
        String email,
        Role role,
        boolean active,
        LocalDateTime registeredAt

) {

    public static MemberListItem from(Account account) {

        return new MemberListItem(
                account.getId(),
                account.getName(),
                account.getEmail(),
                account.getRole(),
                account.isActive(),
                account.getRegisteredAt()
        );
    }

}