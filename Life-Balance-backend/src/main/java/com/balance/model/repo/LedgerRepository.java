package com.balance.model.repo;


import com.balance.model.entity.Ledger;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface LedgerRepository
        extends JpaRepository<Ledger, Long> {


    List<Ledger> findByOwnerId(Long accountId);
    Optional<Ledger> findByIdAndOwnerId(
            Long id,
            Long ownerId
    );
}