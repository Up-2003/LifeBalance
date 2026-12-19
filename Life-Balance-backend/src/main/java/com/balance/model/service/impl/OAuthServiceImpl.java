package com.balance.model.service.impl;


import com.balance.aop.Audit;
import com.balance.dto.OAuthUser;
import com.balance.dto.anonymous.output.AuthResult;
import com.balance.model.entity.Account;
import com.balance.model.entity.AuditLog;
import com.balance.model.entity.SocialAccount;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.entity.enums.Provider;
import com.balance.model.entity.enums.Role;
import com.balance.model.repo.AccountRepository;
import com.balance.model.repo.AuditLogRepository;
import com.balance.model.repo.SocialAccountRepository;
import com.balance.model.service.AccountService;
import com.balance.model.service.OAuthService;
import com.balance.model.service.oauth.AppleVerifier;
import com.balance.model.service.oauth.FacebookVerifier;
import com.balance.model.service.oauth.GoogleVerifier;
import com.balance.model.service.oauth.TikTokVerifier;
import com.balance.security.JwtTokenProvider;
import com.balance.utils.exceptions.BusinessException;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class OAuthServiceImpl implements OAuthService {


    private final AccountRepository accountRepository;
    private final AuditLogRepository auditLogRepository;
    private final JwtTokenProvider tokenProvider;
    private final GoogleVerifier googleVerifier;
    private final TikTokVerifier tikTokVerifier;
    private final FacebookVerifier facebookVerifier;
    private final AppleVerifier appleVerifier;
    private final PasswordEncoder passwordEncoder;
    private final SocialAccountRepository socialAccountRepository;

   @Override
   public AuthResult login(
           Provider provider,
           String credential,
           String codeVerifier
   ){

       OAuthUser user =
               verifyProvider(
                       provider,
                       credential,
                       codeVerifier
               );


       Account account;


       if(user.email() != null){

           account =
                   accountRepository
                           .findOneByEmail(user.email())
                           .map(existing -> {

                               updateProfile(
                                       existing,
                                       user
                               );

                               saveSocialAccount(
                                       existing,
                                       user,
                                       provider
                               );

                               return existing;

                           })
                           .orElseGet(
                                   () -> createAccount(
                                           user,
                                           provider
                                   )
                           );


       }else{


           account =
                   socialAccountRepository
                           .findByProviderAndProviderId(
                                   provider,
                                   user.providerId()
                           )
                           .map(
                                   SocialAccount::getAccount
                           )
                           .orElseGet(
                                   () -> createAccount(
                                           user,
                                           provider
                                   )
                           );

       }


       // ⭐ Audit Login
       saveLoginAudit(
               account,
               provider
       );


       return AuthResult.with(account)

               .provider(
                       provider.name()
               )

               .accessToken(
                       tokenProvider.createAccessToken(account)
               )

               .refreshToken(
                       tokenProvider.createRefreshToken(account)
               )

               .build();

   }private void saveLoginAudit(
            Account account,
            Provider provider
    ){

        AuditLog audit = new AuditLog();


        audit.setAccount(account);


        switch(provider){

            case GOOGLE ->
                    audit.setAction(
                            AuditAction.GOOGLE_LOGIN
                    );


            case FACEBOOK ->
                    audit.setAction(
                            AuditAction.FACEBOOK_LOGIN
                    );


            case TIKTOK ->
                    audit.setAction(
                            AuditAction.TIKTOK_LOGIN
                    );


            case APPLE ->
                    audit.setAction(
                            AuditAction.APPLE_LOGIN
                    );

        }


        audit.setEntityName(
                "SocialAccount"
        );


        audit.setDescription(
                provider.name()
                        + " login successful"
        );


        auditLogRepository.save(audit);

    }

    private void saveSocialAccount(
            Account account,
            OAuthUser user,
            Provider provider
    ){

        SocialAccount social =
                socialAccountRepository
                        .findByAccountAndProvider(
                                account,
                                provider
                        )
                        .orElseGet(
                                SocialAccount::new
                        );


        social.setAccount(account);

        social.setProvider(provider);

        social.setProviderId(
                user.providerId()
        );


        social.setEmail(
                user.email()
        );


        socialAccountRepository.save(social);
    }


    private Account createAccount(
            OAuthUser user,
            Provider provider
    ){
        System.out.println("Provider = " + provider);
        System.out.println("User ID = " + user.providerId());
        System.out.println("Name = " + user.name());
        System.out.println("Email = " + user.email());
        Account account = new Account();

        account.setName(user.name());
        if(user.email()==null){

            account.setEmail(
                    user.providerId()
                            +"@facebook.oauth"
            );

        }else{

            account.setEmail(
                    user.email()
            );

        }


        account.setPassword(
                passwordEncoder.encode(
                        UUID.randomUUID().toString()
                )
        );

        account.setRole(Role.MEMBER);
        account.setActive(true);
        account.setDisabled(false);


        Account saved =
                accountRepository.save(account);



        SocialAccount social =
                new SocialAccount();

        social.setAccount(saved);
        social.setProvider(provider);
        social.setProviderId(user.providerId());
        social.setEmail(
                user.email()
        );


        socialAccountRepository.save(social);


        return saved;
    }

    private Account updateProfile(
            Account account,
            OAuthUser user
    ){

        boolean changed = false;


        if(user.name() != null
                && !user.name().equals(account.getName())){


            account.setName(
                    user.name()
            );

            changed = true;
        }



        if(user.email() != null
                && !user.email().equals(account.getEmail())){


            account.setEmail(
                    user.email()
            );

            changed = true;

        }


        if(changed){

            return accountRepository.save(account);

        }


        return account;

    }



    private OAuthUser verifyProvider(
            Provider provider,
            String credential,
            String codeVerifier
    ){


        return switch(provider){


            case GOOGLE ->
                    verifyGoogle(credential);


            case FACEBOOK ->
                    verifyFacebook(credential);


            case TIKTOK ->
                    verifyTikTok(credential,codeVerifier);


            case APPLE ->
                    verifyApple(credential);


            default ->
                    throw new BusinessException(
                            "Unsupported OAuth provider"
                    );

        };

    }




    private OAuthUser verifyGoogle(
            String credential
    ){

        return googleVerifier.verify(
                credential
        );

    }


    private OAuthUser verifyFacebook(
            String credential

    ){

        return facebookVerifier.verify(
                credential
        );

    }

    private OAuthUser verifyTikTok(
            String credential,
            String codeVerifier
    ){

        return tikTokVerifier.verify(
                credential,
                codeVerifier
        );

    }






    private OAuthUser verifyApple(
            String credential
    ){

        return appleVerifier.verify(
                credential
        );

    }

}