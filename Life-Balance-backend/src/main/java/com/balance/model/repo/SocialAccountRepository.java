package com.balance.model.repo;

import com.balance.model.entity.Account;
import com.balance.model.entity.SocialAccount;
import com.balance.model.entity.enums.Provider;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SocialAccountRepository
        extends JpaRepository<SocialAccount,Long>{

    Optional<SocialAccount>
    findByProviderAndProviderId(
            Provider provider,
            String providerId
    );


    boolean existsByAccountAndProvider(Account account, Provider provider);

    Optional<SocialAccount> findByAccountAndProvider(Account account, Provider provider);
}
