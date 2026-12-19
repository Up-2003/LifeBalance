package com.balance.controller;

import com.balance.model.service.CacheService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class TiktokController {
    private final CacheService cacheService; // သင်သုံးနေသော Cache Service

    @Value("${tiktok.client-key}")
    private String clientKey;

    @Value("${tiktok.redirect-uri}")
    private String redirectUri;

    // 1. TikTok Login စတင်ရန် URL ဖန်တီးပေးသည့် Endpoint
   @GetMapping("/tiktok/callback")
    public String getTikTokLoginUrl() {
        try {
            // 1. Code Verifier ဖန်တီးခြင်း
            SecureRandom secureRandom = new SecureRandom();
            byte[] codeBytes = new byte[32];
            secureRandom.nextBytes(codeBytes);
            String codeVerifier = Base64.getUrlEncoder().withoutPadding().encodeToString(codeBytes);

            // 2. PKCE code_challenge (SHA-256 hash) ဖန်တီးခြင်း
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(codeVerifier.getBytes(StandardCharsets.US_ASCII));
            String codeChallenge = Base64.getUrlEncoder().withoutPadding().encodeToString(hash);

            // 3. State ဖန်တီးခြင်း
            byte[] stateBytes = new byte[16];
            secureRandom.nextBytes(stateBytes);
            String state = Base64.getUrlEncoder().withoutPadding().encodeToString(stateBytes);

            // 4. Cache တွင် သိမ်းဆည်းမည်
            cacheService.put("oauth", state, codeVerifier);

            // 5. TikTok Authorization URL ထုတ်ပေးခြင်း (code_challenge နှင့် code_challenge_method=S256 ပါဝင်ရပါမည်)
            return "https://www.tiktok.com/v2/auth/authorize/" +
                    "?client_key=" + clientKey +
                    "&scope=user.info.profile" +
                    "&response_type=code" +
                    "&redirect_uri=" + redirectUri +
                    "&state=" + state +
                    "&code_challenge=" + codeChallenge +
                    "&code_challenge_method=S256";

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate TikTok login URL", e);
        }
    }


}
