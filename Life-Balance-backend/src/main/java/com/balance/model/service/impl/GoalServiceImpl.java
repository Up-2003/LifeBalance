package com.balance.model.service.impl;


import com.balance.aop.Audit;
import com.balance.dto.goal.GoalRequest;
import com.balance.dto.goal.GoalResponse;

import com.balance.mapper.GoalMapper;

import com.balance.model.entity.Account;
import com.balance.model.entity.Goal;

import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.AccountRepository;
import com.balance.model.repo.GoalRepository;

import com.balance.security.SecurityUtils;
import com.balance.model.service.GoalService;

import com.balance.utils.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.util.List;


@Service
@RequiredArgsConstructor
public class GoalServiceImpl
        implements GoalService {



    private final GoalRepository goalRepository;

    private final AccountRepository accountRepository;

    private final GoalMapper mapper;



    @Override
    @Audit(
            action = AuditAction.CREATE,
            entity="Goal",
            description = "Goal created"
    )
    public GoalResponse create(
            GoalRequest request) {


        Long accountId =
                SecurityUtils.getCurrentUserId();



        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Account not found"
                                )
                        );


        Goal goal = new Goal();


        goal.setName(
                request.getName()
        );


        goal.setTargetAmount(
                request.getTargetAmount()
        );


        goal.setCurrentAmount(
                BigDecimal.ZERO
        );


        goal.setTargetDate(
                request.getTargetDate()
        );


        goal.setStatus(
                Goal.Status.ACTIVE
        );


        goal.setAccount(
                account
        );

        Goal saved =
                goalRepository.save(goal);

        return mapper.toResponse(saved);

    }

    @Override
    public List<GoalResponse> findAll(){


        Long accountId =
                SecurityUtils.getCurrentUserId();



        return goalRepository
                .findByAccountId(accountId)

                .stream()

                .map(mapper::toResponse)

                .toList();

    }

    @Override
    public GoalResponse findById(Long id){
        Long userId =
                SecurityUtils.getCurrentUserId();



        Goal goal =
                goalRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Goal not found"));



        return mapper.toResponse(goal);

    }

    @Override
    @Transactional
    @Audit(
            action = AuditAction.UPDATE,
            entity = "Goal",
            description = "Goal updated"
    )
    public GoalResponse update(
            Long id,
            GoalRequest request){



        Long userId =
                SecurityUtils.getCurrentUserId();



        Goal goal =
                goalRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Goal not found"));



        goal.setName(
                request.getName()
        );


        goal.setTargetAmount(
                request.getTargetAmount()
        );

        goal.setTargetDate(request.getTargetDate());



        Goal updated =
                goalRepository.save(goal);



        return mapper.toResponse(updated);

    }

    @Override
    @Transactional
    @Audit(
            action = AuditAction.DELETE,
            entity = "Goal",
            description = "Goal deleted"
    )
    public void delete(Long id){



        Long userId =
                SecurityUtils.getCurrentUserId();



        Goal goal =
                goalRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Goal not found"));



        goalRepository.delete(goal);

    }

    @Override
    @Transactional
    public GoalResponse addAmount(Long goalId, BigDecimal amount) {

        Long accountId =
                SecurityUtils.getCurrentUserId();


        Goal goal =
                goalRepository.findById(goalId)
                        .orElseThrow(
                                () -> new RuntimeException("Goal not found")
                        );


        // security check
        if(!goal.getAccount()
                .getId()
                .equals(accountId)){

            throw new RuntimeException(
                    "You cannot update this goal"
            );
        }


        BigDecimal currentAmount =
                goal.getCurrentAmount()
                        .add(amount);


        // prevent exceed target
        if(currentAmount.compareTo(
                goal.getTargetAmount()
        ) > 0){

            throw new RuntimeException(
                    "Amount exceeds target"
            );
        }


        goal.setCurrentAmount(currentAmount);


        // completed check
        if(currentAmount.compareTo(
                goal.getTargetAmount()
        ) == 0){

            goal.setStatus(
                    Goal.Status.COMPLETED
            );
        }


        Goal saved =
                goalRepository.save(goal);


        return mapper.toResponse(saved);
    }
    }
