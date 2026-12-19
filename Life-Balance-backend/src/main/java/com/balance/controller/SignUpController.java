package com.balance.controller;



import com.balance.dto.anonymous.input.SignUpForm;
import com.balance.dto.DataModificationResult;
import com.balance.dto.anonymous.output.SignUpResponse;
import com.balance.model.entity.Account;
import com.balance.model.service.SignUpService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;


@RestController
@RequestMapping("/api/auth/signup")
@RequiredArgsConstructor
public class SignUpController {


    private final SignUpService service;


    @PostMapping
    public SignUpResponse signup(
            @RequestBody SignUpForm form
    ){

        Account account = service.request(form);


        return new SignUpResponse(
                "Account signup completed successfully."
        );
    }

}
