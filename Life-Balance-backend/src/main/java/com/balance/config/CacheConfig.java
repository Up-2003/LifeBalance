package com.balance.config;


import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import java.time.Duration;


@Configuration
public class CacheConfig {


    @Bean
    public CacheManager cacheManager(){


        CaffeineCacheManager manager =
                new CaffeineCacheManager();


        manager.setCaffeine(
                Caffeine.newBuilder()

                        // maximum data
                        .maximumSize(10000)

                        // expire after 10 minutes
                        .expireAfterWrite(
                                Duration.ofMinutes(10)
                        )
        );


        return manager;
    }

}