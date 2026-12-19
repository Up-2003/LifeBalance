package com.balance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
@SpringBootApplication(
		scanBasePackages = "com.balance"
)

@EnableJpaAuditing
@EnableCaching

public class LifeBalanceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LifeBalanceApplication.class, args);
	}

}
