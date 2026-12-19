package com.balance.dto.tiktok;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TikTokTokenResponse(
        @JsonProperty("access_token")
        String accessToken,


        @JsonProperty("refresh_token")
        String refreshToken,


        @JsonProperty("expires_in")
        Long expiresIn,


        @JsonProperty("open_id")
        String openId

) {
}

