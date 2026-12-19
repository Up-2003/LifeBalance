package com.balance.config;
import com.balance.model.entity.SocialAccount;
import com.balance.model.entity.enums.Provider;
import com.balance.model.service.oauth.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class OAuthConfig {
    @Bean
    Map<Provider, OAuthVerifier> verifiers(
            GoogleVerifier google,
            FacebookVerifier facebook,
            TikTokVerifier tiktok,
            AppleVerifier apple
    ){

        return Map.of(
                Provider.GOOGLE, google,
                Provider.FACEBOOK, facebook,
                Provider.TIKTOK, tiktok,
                Provider.APPLE, apple
        );
    }

}

