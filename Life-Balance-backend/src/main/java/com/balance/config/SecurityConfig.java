package com.balance.config;


import com.balance.security.JwtTokenFilter;
import com.balance.utils.exceptions.handlers.SecurityExceptionHandler;

import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.ExceptionTranslationFilter;


@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {


    private final SecurityExceptionHandler securityExceptionHandler;



    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtTokenFilter jwtTokenFilter
    ) throws Exception {


        http
                .csrf(csrf -> csrf.disable())

                .cors(Customizer.withDefaults())


                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )


                .authorizeHttpRequests(auth -> auth


                        // Login/Register/Refresh
                        .requestMatchers(
                                "/api/auth/**"
                        )
                        .permitAll()
                        .requestMatchers(
                                "/api/accounts/**"
                        )
                        .authenticated()


                        // ADMIN APIs
                        .requestMatchers(
                                "/api/admin/**"
                        )
                        .hasRole("ADMIN")


                        // MEMBER APIs
                        .requestMatchers(
                                "/api/member/**"
                        )
                        .hasRole("MEMBER")


                        // Others need JWT
                        .anyRequest()
                        .authenticated()
                )


                .exceptionHandling(exception -> exception

                        .authenticationEntryPoint(
                                securityExceptionHandler
                        )

                        .accessDeniedHandler(
                                securityExceptionHandler
                        )
                )


                .addFilterAfter(
                        jwtTokenFilter,
                        ExceptionTranslationFilter.class
                );


        return http.build();
    }



    @Bean
    PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();
    }



    @Bean
    AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration
    ) throws Exception {

        return configuration.getAuthenticationManager();
    }

}