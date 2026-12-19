package com.balance.model.repo;

import com.balance.model.entity.Goal;
import com.balance.model.entity.Goal.Status;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface GoalRepository
        extends JpaRepository<Goal, Long> {


    List<Goal> findByAccountId(Long accountId);


    List<Goal> findByAccountIdAndStatus(
            Long accountId,
            Status status
    );
    Optional<Goal> findByIdAndAccountId(
            Long id,
            Long accountId);
}