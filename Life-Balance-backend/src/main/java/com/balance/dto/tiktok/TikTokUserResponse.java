package com.balance.dto.tiktok;


import com.fasterxml.jackson.annotation.JsonProperty;

public record TikTokUserResponse(
        Data data
) {
    public record Data(
            User user
    ){
    }

    public record User(
            @JsonProperty("open_id")

            String openId


    ){}

}

