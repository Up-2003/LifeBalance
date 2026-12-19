package com.balance.dto;

public record OAuthUser(
        String providerId,
        String email,
        String name
){}

