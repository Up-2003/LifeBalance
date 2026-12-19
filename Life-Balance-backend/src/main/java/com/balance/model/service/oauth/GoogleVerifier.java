package com.balance.model.service.oauth;


import com.balance.dto.OAuthUser;
import com.balance.dto.OAuthUser;
import com.balance.utils.exceptions.TokenExpirationException;
import com.balance.utils.exceptions.TokenInvalidationException;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


import java.util.Collections;



@Component
public class GoogleVerifier
        implements OAuthVerifier {


    @Value("${google.client-id}")
    private String clientId;



    @Override
    public OAuthUser verify(String token) {


        try {


            GoogleIdTokenVerifier verifier =
                    new GoogleIdTokenVerifier
                            .Builder(
                            new NetHttpTransport(),
                            GsonFactory.getDefaultInstance()
                    )
                            .setAudience(
                                    Collections.singletonList(
                                            clientId
                                    )
                            )
                            .build();



            GoogleIdToken idToken =
                    verifier.verify(token);



            if(idToken == null){

                throw new TokenInvalidationException(
                        "Invalid Google token"
                );
            }



            GoogleIdToken.Payload payload =
                    idToken.getPayload();



            // issuer check

            String issuer =
                    payload.getIssuer();



            if(!issuer.equals(
                    "https://accounts.google.com")
                    &&
                    !issuer.equals(
                            "accounts.google.com")){


                throw new TokenInvalidationException(
                        "Invalid Google issuer"
                );
            }




            // expiration check

            if(payload.getExpirationTimeSeconds()
                    <
                    System.currentTimeMillis()/1000){


                throw new TokenExpirationException(
                        "Google token expired"
                );
            }




            String googleId =
                    payload.getSubject();



            String email =
                    payload.getEmail();



            String name =
                    (String) payload.get(
                            "name"
                    );



            if(googleId == null){

                throw new TokenInvalidationException(
                        "Missing Google user id"
                );
            }




            return new OAuthUser(

                    googleId,

                    email,

                    name
            );



        } catch (
                TokenExpirationException |
                TokenInvalidationException e
        ){

            throw e;


        } catch(Exception e){

            throw new TokenInvalidationException(
                    "Google authentication failed"
            );
        }

    }

}