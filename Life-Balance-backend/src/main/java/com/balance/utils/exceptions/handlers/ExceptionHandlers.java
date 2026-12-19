package com.balance.utils.exceptions.handlers;

import com.balance.utils.exceptions.BusinessException;
import com.balance.utils.exceptions.ErrorResponse;
import com.balance.utils.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ExceptionHandlers {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException e){

        String message =
                e.getFieldErrors()
                        .stream()
                        .map(x -> x.getDefaultMessage())
                        .findFirst()
                        .orElse("Validation error");


        return ResponseEntity
                .badRequest()
                .body(
                        new ErrorResponse(
                                false,
                                message,
                                LocalDateTime.now()
                        )
                );
    }



    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            ResourceNotFoundException e){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        new ErrorResponse(
                                false,
                                e.getMessage(),
                                LocalDateTime.now()
                        )
                );
    }



    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(
            BusinessException e){

        return ResponseEntity
                .badRequest()
                .body(
                        new ErrorResponse(
                                false,
                                e.getMessage(),
                                LocalDateTime.now()
                        )
                );
    }



    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuth(
            AuthenticationException e){

        String message=switch(e){

            case UsernameNotFoundException ex ->
                    "Invalid email.";

            case BadCredentialsException ex ->
                    "Invalid password.";

            case DisabledException ex ->
                    "Account is disabled.";

            case LockedException ex ->
                    "Account is locked.";

            default ->
                    "Authentication failed.";
        };


        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(
                        new ErrorResponse(
                                false,
                                message,
                                LocalDateTime.now()
                        )
                );
    }



    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(
            AccessDeniedException e){

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(
                        new ErrorResponse(
                                false,
                                "Permission denied.",
                                LocalDateTime.now()
                        )
                );
    }



    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(
            Exception e){

        e.printStackTrace();

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        new ErrorResponse(
                                false,
                                "Internal server error.",
                                LocalDateTime.now()
                        )
                );
    }

}
