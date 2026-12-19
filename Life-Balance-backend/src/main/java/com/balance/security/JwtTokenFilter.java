package com.balance.security;


import com.balance.utils.exceptions.TokenExpirationException;
import com.balance.utils.exceptions.TokenInvalidationException;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;


@Component
@RequiredArgsConstructor
public class JwtTokenFilter extends OncePerRequestFilter {


    private final JwtTokenProvider tokenProvider;


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    )
            throws ServletException, IOException {


        String authHeader =
                request.getHeader("Authorization");


        try {

            if(StringUtils.hasText(authHeader)
                    && authHeader.startsWith(JwtTokenProvider.PREFIX)){


                String token =
                        authHeader.substring(
                                JwtTokenProvider.PREFIX.length()
                        );
                System.out.println("JWT TOKEN = " + token);


                var authentication =
                        tokenProvider.parseAccess(token);


                if(authentication != null){

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authentication);
                }
            }


        } catch (ExpiredJwtException e){

            throw new TokenExpirationException(
                    "Access token expired. Please login again."
            );


        } catch (JwtException e){

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            response.setContentType(
                    "application/json"
            );

            response.getWriter()
                    .write("""
        {
          "success":false,
          "message":"Invalid token"
        }
        """);

            return;
        }


        filterChain.doFilter(request,response);

    }


}