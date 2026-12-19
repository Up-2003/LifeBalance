package com.balance.config;


import com.balance.model.entity.Account;
import com.balance.model.entity.enums.Role;
import com.balance.model.repo.AccountRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class SecurityUserInitializer {


    @Value("admin@gmail.com")
    private String username;


    @Value("${app.admin.password}")
    private String password;



    @Bean
    ApplicationRunner initializer(
            AccountRepository repo,
            PasswordEncoder encoder
    ){

        return args -> {


            if(!repo.existsByEmail(username)){


                Account admin = new Account();


                admin.setName(
                        "Admin User"
                );


                admin.setEmail(
                        username
                );


                admin.setPassword(
                        encoder.encode(password)
                );


                // IMPORTANT
                admin.setRole(
                        Role.ADMIN
                );


                admin.setActive(true);

                admin.setDisabled(false);


                repo.save(admin);

            }

        };

    }

}
