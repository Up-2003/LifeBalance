package com.balance.model.service.oauth;

import com.balance.dto.OAuthUser;
import com.balance.dto.facebook.FacebookTokenResponse;
import com.balance.dto.facebook.FacebookUserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class FacebookVerifier
        implements OAuthVerifier {


    private final RestClient restClient;


    @Value("${facebook.app-id}")
    private String appId;


    @Value("${facebook.app-secret}")
    private String appSecret;


    @Value("${facebook.redirect-uri}")
    private String redirectUri;


    @Override
    public OAuthUser verify(String code) {


        FacebookTokenResponse token =
                exchangeCode(code);


        FacebookUserResponse user =
                getUser(
                        token.accessToken()
                );


        return new OAuthUser(

                user.id(),

                user.email(),

                user.name()
        );

    }


    private FacebookTokenResponse exchangeCode(
            String code) {


        return restClient.get()

                .uri(uriBuilder ->
                        uriBuilder

                                .scheme("https")

                                .host("graph.facebook.com")

                                .path("/v20.0/oauth/access_token")

                                .queryParam(
                                        "client_id",
                                        appId
                                )

                                .queryParam(
                                        "client_secret",
                                        appSecret
                                )

                                .queryParam(
                                        "redirect_uri",
                                        redirectUri
                                )

                                .queryParam(
                                        "code",
                                        code
                                )

                                .build()
                )

                .retrieve()

                .body(
                        FacebookTokenResponse.class
                );
    }



   private FacebookUserResponse getUser(String accessToken) {

        return restClient.get()
                .uri(uriBuilder ->
                        uriBuilder
                                .scheme("https")
                                .host("graph.facebook.com")
                                .path("/me")
                                .queryParam(
                                        "fields",
                                        "id,name,email"
                                )
                                .build()
                )
                .header(
                        "Authorization",
                        "Bearer " + accessToken
                )
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()/// -- ဒီနေရာမှာ Request ကို ပို့ပြီး Response ကို ဖမ်းယူပါတယ်
                .body(FacebookUserResponse.class);
    }
}
