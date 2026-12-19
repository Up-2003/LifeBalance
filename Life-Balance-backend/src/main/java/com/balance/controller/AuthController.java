package com.balance.controller;


import com.balance.dto.MessageResponse;
import com.balance.dto.anonymous.input.OAuthSignInForm;
import com.balance.dto.anonymous.input.SignInForm;
import com.balance.dto.anonymous.input.TokenForm;
import com.balance.dto.anonymous.output.AuthResult;

import com.balance.model.entity.enums.Provider;
import com.balance.model.service.AccountService;
import com.balance.model.service.CacheService;
import com.balance.model.service.OAuthService;

import com.balance.security.JwtTokenProvider;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AccountService accountService;

    private final JwtTokenProvider tokenProvider;

    private final OAuthService oauthService;

    private final AuthenticationManager authenticationManager;
    private final CacheService cacheService;




    @PostMapping("/signin")
    public AuthResult signIn(
            @Validated @RequestBody SignInForm form
    ){

        return signIn(
                form.authentication()
        );
    }



    @PostMapping("/refresh")
    public AuthResult refresh(
            @Validated @RequestBody TokenForm form
    ){

        Authentication auth =
                tokenProvider.parseRefresh(
                        form.token()
                );

        return accountService.refresh(auth);
    }



    private AuthResult signIn(Authentication authentication){

        Authentication auth =
                authenticationManager.authenticate(
                        authentication
                );


        return accountService.signin(auth);
    }


    /*
    @GetMapping("/tiktok/callback")
    public AuthResult callback(
            @RequestParam String code,
            @RequestParam String state
    ){


        String codeVerifier =
                cacheService.get(
                        "oauth",
                        state,
                        String.class
                );


        return oauthService.login(
                Provider.TIKTOK,
                code,
                codeVerifier
        );

    }*//**
    @GetMapping("/facebook/callback")
    public AuthResult facebookCallback(
            @RequestParam String code
    ){

        return oauthService.login(
                Provider.FACEBOOK,
                code,
                null
        );
    }**/
    @PostMapping("/oauth/signin")
    public AuthResult oauthLogin(
            @Valid @RequestBody OAuthSignInForm form
    ){

        return oauthService.login(
                form.provider(),
                form.credential(),
                form.codeVerifier()
        );
    }
    @PostMapping("/signout")
    public ResponseEntity<MessageResponse> logout(
            @Valid @RequestBody TokenForm form
    ) {
        accountService.logout(form.token());

        return ResponseEntity.ok(new MessageResponse("Signed out successfully!"));
    }


}