package com.balance.model.service.impl;


import com.balance.aop.Audit;
import com.balance.dto.anonymous.output.AuthResult;
import com.balance.model.entity.Account;
import com.balance.model.entity.AuditLog;
import com.balance.model.entity.RefreshToken;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.AccountRepository;
import com.balance.model.repo.AuditLogRepository;
import com.balance.model.repo.RefreshTokenRepository;
import com.balance.model.service.AccountService;
import com.balance.model.service.AuditService;
import com.balance.security.JwtTokenProvider;
import com.balance.utils.exceptions.BusinessException;
import com.balance.utils.exceptions.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;



@Service
@RequiredArgsConstructor
public class AccountServiceImpl
        implements AccountService {


    private final JwtTokenProvider tokenProvider;
    private final AccountRepository accountRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final AuditLogRepository auditLogRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditService auditService;



    @Override

    public Account findByEmail(String email){


        return accountRepository
                .findOneByEmail(email)

                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Account not found with email : "
                                        + email
                        )
                );
    }



    @Override
    public Account findById(Long id){


        return accountRepository
                .findById(id)

                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Account not found : "
                                        + id
                        )
                );
    }

    @Override
    @Audit(
            action = AuditAction.CREATE,
            entity="Account",
            description = "New account created"
    )
    public Account create(Account account){


        account.setPassword(
                passwordEncoder.encode(
                        account.getPassword()
                )
        );


        account.setActive(true);

        account.setDisabled(false);


        return accountRepository.save(account);
    }





    @Override
    @Audit(
            action = AuditAction.UPDATE,
            entity="Account",
            description = "New account updated"
    )
    public Account update(Account account){


        Account current =
                findById(account.getId());


        current.setName(
                account.getName()
        );


        current.setEmail(
                account.getEmail()
        );


        return accountRepository.save(current);
    }




    @Override
    @Audit(
            action = AuditAction.PASSWORD_CHANGE,
            entity="Account",
            description = "Password Changed"
    )
    public void changePassword(
            Long accountId,
            String password
    ){


        Account account =
                findById(accountId);



        account.setPassword(
                passwordEncoder.encode(password)
        );


        accountRepository.save(account);

    }





    @Override
    @Audit(
            action = AuditAction.DISABLE_ACCOUNT,
            entity="Account",
            description = "Account disable"
    )
    public void disable(Long id){


        Account account =
                findById(id);


        account.setDisabled(true);
        account.setActive(false);


        accountRepository.save(account);

    }


    @Override
    @Audit(
            action = AuditAction.ACTIVE_ACCOUNT,
            entity="Account",
            description = "Account Activate"
    )
    public void activate(Long id){


        Account account =
                findById(id);


        account.setDisabled(false);


        account.setActive(true);


        accountRepository.save(account);

    }



    @Override
    public List<Account> findAll(){

        return accountRepository.findAll();

    }

    @Override
    @Transactional
    public AuthResult refresh(Authentication auth){


        Account account =
                accountRepository.findByEmail(auth.getName())
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Account not found"
                                )
                        );


        String accessToken =
                tokenProvider.createAccessToken(account);


        String refreshToken =
                tokenProvider.createRefreshToken(account);



        saveRefreshToken(
                account,
                refreshToken
        );



        return AuthResult.with(account)
                .provider("LOCAL")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

    }




    private void saveRefreshToken(
            Account account,
            String refreshToken
    ){

        RefreshToken entity =
                new RefreshToken();

        entity.setToken(refreshToken);

        entity.setAccount(account);

        entity.setRevoked(false);


        refreshTokenRepository.save(entity);

    }

    @Override
    @Transactional
    public void logout(String refreshToken) {


        RefreshToken storedToken =
                refreshTokenRepository
                        .findByToken(refreshToken)
                        .orElseThrow(
                                () -> new BusinessException(
                                        "Invalid refresh token"
                                )
                        );


        Account account =
                storedToken.getAccount();


        storedToken.setRevoked(true);

        refreshTokenRepository.save(storedToken);



        AuditLog auditLog = new AuditLog();

        auditLog.setAccount(account);

        auditLog.setAction(
                AuditAction.SIGN_OUT
        );

        auditLog.setEntityName(
                "Account"
        );

        auditLog.setDescription(
                "Account SignOut"
        );


        auditLogRepository.save(auditLog);

    }
    @Override
    @Transactional
    public AuthResult signin(Authentication auth){


        Account account =
                accountRepository.findByEmail(auth.getName())
                        .orElseThrow(
                                () -> new BusinessException(
                                        "Account not found"
                                )
                        );


        auditService.logAction(

                account.getId(),

                AuditAction.SIGN_IN,

                "Account",

                "Account signin"

        );


        String accessToken =
                tokenProvider.createAccessToken(account);


        String refreshToken =
                tokenProvider.createRefreshToken(account);


        RefreshToken entity =
                new RefreshToken();

        entity.setToken(refreshToken);

        entity.setAccount(account);

        entity.setRevoked(false);


        refreshTokenRepository.save(entity);



        return AuthResult.with(account)

                .provider("LOCAL")

                .accessToken(accessToken)

                .refreshToken(refreshToken)

                .build();

    }

}