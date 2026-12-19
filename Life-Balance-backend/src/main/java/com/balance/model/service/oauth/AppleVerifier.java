package com.balance.model.service.oauth;


import com.balance.dto.OAuthUser;
import com.balance.utils.exceptions.TokenInvalidationException;
import com.balance.utils.exceptions.TokenExpirationException;

import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.SignedJWT;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


import java.net.URL;
import java.util.Date;



@Component
@RequiredArgsConstructor
public class AppleVerifier
        implements OAuthVerifier {



    @Value("${apple.client-id}")
    private String clientId;



    @Override
    public OAuthUser verify(
            String identityToken) {


        try {


            SignedJWT jwt =
                    SignedJWT.parse(
                            identityToken
                    );



            // 1. Verify Signature

            RSAKey publicKey =
                    getApplePublicKey(jwt);



            boolean valid =
                    jwt.verify(
                            new RSASSAVerifier(
                                    publicKey
                            )
                    );


            if(!valid){

                throw new TokenInvalidationException(
                        "Invalid Apple token signature"
                );
            }



            var claims =
                    jwt.getJWTClaimsSet();



            // 2. Check issuer

            if(!"https://appleid.apple.com"
                    .equals(
                            claims.getIssuer()
                    )){


                throw new TokenInvalidationException(
                        "Invalid Apple issuer"
                );
            }




            // 3. Check audience

            if(!claims
                    .getAudience()
                    .contains(clientId)){


                throw new TokenInvalidationException(
                        "Invalid Apple client"
                );
            }




            // 4. Check expiration

            Date expiration =
                    claims.getExpirationTime();


            if(expiration == null ||
                    expiration.before(
                            new Date()
                    )){


                throw new TokenExpirationException(
                        "Apple token expired"
                );
            }

            // 5. Get Apple user id

            String appleId =
                    claims.getSubject();



            if(appleId == null){

                throw new TokenInvalidationException(
                        "Missing Apple user id"
                );
            }


            String email =
                    claims.getStringClaim(
                            "email"
                    );
            return new OAuthUser(
                    appleId,
                    email,
                    "Apple User"
            );



        } catch (
                TokenExpirationException |
                TokenInvalidationException e
        ){

            throw e;


        } catch(Exception e){


            throw new TokenInvalidationException(
                    "Apple authentication failed"
            );

        }

    }


    private RSAKey getApplePublicKey(
            SignedJWT jwt)
            throws Exception {

        JWKSet keys =
                JWKSet.load(
                        new URL(
                                "https://appleid.apple.com/auth/keys"
                        )
                );

        String keyId =
                jwt
                        .getHeader()
                        .getKeyID();

        JWK key =
                keys.getKeyByKeyId(
                        keyId
                );


        if(key == null){

            throw new Exception(
                    "Apple public key not found"
            );
        }

        return key.toRSAKey();

    }

}