package com.balance.model.service.oauth;


import com.balance.dto.OAuthUser;
import com.balance.dto.tiktok.TikTokTokenResponse;
import com.balance.dto.tiktok.TikTokUserResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;


@Component
@RequiredArgsConstructor
public class TikTokVerifier implements OAuthVerifier {


    private final RestClient restClient;


    @Value("${tiktok.client-key}")
    private String clientKey;


    @Value("${tiktok.client-secret}")
    private String clientSecret;


    @Value("${tiktok.redirect-uri}")
    private String redirectUri;



    /**
     * Normal OAuthVerifier interface
     */
    @Override
    public OAuthUser verify(String code) {

        return verify(
                code,
                null
        );
    }



    /**
     * TikTok PKCE verify
     */
    public OAuthUser verify(
            String code,
            String codeVerifier
    ){


        TikTokTokenResponse token =
                exchangeToken(
                        code,
                        codeVerifier
                );


        TikTokUserResponse response =
                getUser(
                        token.accessToken()
                );


        var user =
                response.data()
                        .user();



        return new OAuthUser(

                user.openId(),

                null,
                "TikTok User"

        );

    }



    private TikTokTokenResponse exchangeToken(
            String code,
            String codeVerifier
    ){


        MultiValueMap<String,String> body =
                new LinkedMultiValueMap<>();


        body.add(
                "client_key",
                clientKey
        );


        body.add(
                "client_secret",
                clientSecret
        );


        body.add(
                "code",
                code
        );


        body.add(
                "grant_type",
                "authorization_code"
        );


        body.add(
                "redirect_uri",
                redirectUri
        );


        /*
         TikTok PKCE
         */
        if(codeVerifier != null){

            body.add(
                    "code_verifier",
                    codeVerifier
            );

        }



        return restClient.post()

                .uri(
                        "https://open.tiktokapis.com/v2/oauth/token/"
                )

                .contentType(
                        MediaType.APPLICATION_FORM_URLENCODED
                )

                .body(body)

                .retrieve()

                .body(
                        TikTokTokenResponse.class
                );

    }




    private TikTokUserResponse getUser(
            String accessToken
    ){


        return restClient.get()

                .uri(
                        "https://open.tiktokapis.com/v2/user/info/?fields=open_id"
                )

                .header(
                        "Authorization",
                        "Bearer " + accessToken
                )

                .retrieve()

                .body(
                        TikTokUserResponse.class
                );

    }

}