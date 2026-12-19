package com.balance.security;


import com.balance.model.entity.Account;
import com.balance.utils.exceptions.TokenExpirationException;
import com.balance.utils.exceptions.TokenInvalidationException;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.Date;


@Service
@RequiredArgsConstructor
public class JwtTokenProvider {


    private final UserDetailsService userDetailsService;


    public static final String PREFIX = "Bearer ";



    public enum Type {
        ACCESS,
        REFRESH
    }



    @Value("${app.jwt.issuer}")
    private String issuer;



    @Value("${app.jwt.access-life}")
    private int accessLife;



    @Value("${app.jwt.refresh-life}")
    private int refreshLife;



    @Value("${app.jwt.secret}")
    private String secret;




    private SecretKey getKey(){

        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }



    // ==============================
    // CREATE ACCESS TOKEN
    // ==============================

    public String createAccessToken(Account account){
        System.out.println(
                "JWT ROLE = " + account.getRole()
        );

        return generate(
                Type.ACCESS,
                account.getEmail(),
                "ROLE_" + account.getRole().name()
        );

    }




    // ==============================
    // CREATE REFRESH TOKEN
    // ==============================

    public String createRefreshToken(Account account){

        return generate(
                Type.REFRESH,
                account.getEmail(),
                "ROLE_" + account.getRole().name()
        );

    }





    private String generate(
            Type type,
            String email,
            String role
    ){

        Date now = new Date();


        return Jwts.builder()

                .subject(email)

                .claim(
                        "role",
                        role
                )

                .claim(
                        "type",
                        type.name()
                )

                .issuer(issuer)

                .issuedAt(now)

                .expiration(
                        getExpiration(type, now)
                )

                .signWith(getKey())

                .compact();

    }





    // ==============================
    // PARSE ACCESS TOKEN
    // ==============================

    public Authentication parseAccess(
            String token
    ){

        return parse(
                Type.ACCESS,
                token
        );

    }





    // ==============================
    // PARSE REFRESH TOKEN
    // ==============================

    public Authentication parseRefresh(
            String token
    ){

        return parse(
                Type.REFRESH,
                token
        );

    }







    public Authentication parse(
            Type type,
            String token
    ){

        try {


            var payload =
                    Jwts.parser()

                            .requireIssuer(issuer)

                            .verifyWith(getKey())

                            .build()

                            .parseSignedClaims(token)

                            .getPayload();



            String tokenType =
                    payload.get(
                            "type",
                            String.class
                    );



            if(!type.name().equals(tokenType)){

                throw new TokenInvalidationException(
                        "Invalid token type"
                );

            }



            var userDetails =
                    userDetailsService
                            .loadUserByUsername(
                                    payload.getSubject()
                            );



            return UsernamePasswordAuthenticationToken.authenticated(

                    userDetails,

                    null,

                    userDetails.getAuthorities()

            );



        }catch(ExpiredJwtException e){


            throw new TokenExpirationException(
                    "Token expired"
            );



        }catch(JwtException e){


            throw new TokenInvalidationException(
                    "Invalid token"
            );

        }

    }





    private Date getExpiration(
            Type type,
            Date now
    ){


        Calendar calendar =
                Calendar.getInstance();


        calendar.setTime(now);



        calendar.add(

                Calendar.MINUTE,

                type == Type.ACCESS
                        ? accessLife
                        : refreshLife

        );


        return calendar.getTime();

    }

}