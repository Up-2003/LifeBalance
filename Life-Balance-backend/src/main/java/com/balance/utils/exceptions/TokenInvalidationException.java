package com.balance.utils.exceptions;

public class TokenInvalidationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public TokenInvalidationException() {
        super("Access token is invalid.");
    }

    public TokenInvalidationException(String message) {
        super(message);
    }
}