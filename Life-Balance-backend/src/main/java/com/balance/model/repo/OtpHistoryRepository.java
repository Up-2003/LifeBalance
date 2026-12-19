package com.balance.model.repo;

import com.balance.model.entity.OtpHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface OtpHistoryRepository extends JpaRepository<OtpHistory, UUID> {


    Optional<OtpHistory>
    findTopByEmailAndOperationOrderBySendAtDesc(
            String email,
            OtpHistory.Operation operation
    );
}
