package com.balance.dto.facebook;

public record FacebookTokenResponse(

        String access_token,

        int expires_in,

        String token_type

){

    public String accessToken(){
        return access_token;
    }

}
