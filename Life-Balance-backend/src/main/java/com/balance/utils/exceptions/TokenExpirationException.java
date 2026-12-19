package com.balance.utils.exceptions;

import org.springframework.security.core.AuthenticationException;

public class TokenExpirationException extends AuthenticationException {

    private static final long serialVersionUID = 1L;

    public TokenExpirationException() {
        super("Access token is expired. Please login again.");
    }

    public TokenExpirationException(String message) {
        super(message);
    }
}