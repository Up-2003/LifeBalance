package com.balance.model.service.impl;

import com.balance.aop.Audit;
import com.balance.dto.transaction.TransactionRequest;
import com.balance.dto.transaction.TransactionResponse;
import com.balance.mapper.TransactionMapper;
import com.balance.model.entity.*;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.*;
import com.balance.model.service.TransactionService;
import com.balance.security.SecurityUtils;
import com.balance.utils.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.List;

import static com.balance.model.entity.Transaction.TransactionType.EXPENSE;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{

    private final TransactionRepository transactionRepository;
    private final LedgerRepository ledgerRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final CategoryRepository categoryRepository;
    private final BudgetRepository budgetRepository;
    private final GoalRepository goalRepository;
    private final NotificationRepository notificationRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper mapper;

    @Override
    @Transactional
    @Audit(
            action = AuditAction.CREATE,
            entity = "Transaction",
            description = "Transaction Created"
    )
    
    public TransactionResponse create(TransactionRequest request) {

        Long accountId = SecurityUtils.getCurrentUserId();


        // 1. Account check
        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(() ->
                                new BusinessException("Account not found")
                        );


        // 2. Ledger owner check
        Ledger ledger =
                ledgerRepository
                        .findByIdAndOwnerId(
                                request.getLedgerId(),
                                accountId
                        )
                        .orElseThrow(() ->
                                new BusinessException("Ledger not found")
                        );


        // 3. Category owner check
        Category category =
                categoryRepository
                        .findByIdAndAccountId(
                                request.getCategoryId(),
                                accountId
                        )
                        .orElseThrow(() ->
                                new BusinessException("Category not found")
                        );


        // 4. Create Transaction
        Transaction transaction = new Transaction();

        transaction.setTitle(request.getTitle());
        transaction.setDescription(request.getDescription());
        transaction.setAmount(request.getAmount());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setType(request.getType());
        transaction.setPaymentMethod(request.getPaymentMethod());

        transaction.setAccount(account);
        transaction.setLedger(ledger);
        transaction.setCategory(category);


        Transaction savedTransaction =
                transactionRepository.save(transaction);



        // 5. Calculate current ledger balance

        BigDecimal balance =
                ledgerEntryRepository
                        .findByLedgerId(ledger.getId())
                        .stream()
                        .map(LedgerEntry::getAmount)
                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );


        BigDecimal entryAmount;


        if(request.getType() == Transaction.TransactionType.EXPENSE){

            balance =
                    balance.subtract(
                            request.getAmount()
                    );

            entryAmount =
                    request.getAmount()
                            .negate();

        }else{

            balance =
                    balance.add(
                            request.getAmount()
                    );

            entryAmount =
                    request.getAmount();
        }



        // 6. Create Ledger Entry

        LedgerEntry entry = new LedgerEntry();

        entry.setLedger(ledger);
        entry.setParticular(
                transaction.getTitle()
        );

        entry.setAmount(entryAmount);

        entry.setLastBalance(balance);


        ledgerEntryRepository.save(entry);



        // 7. Update Budget (Only Expense)

        if(request.getType() == Transaction.TransactionType.EXPENSE){


            YearMonth month =
                    YearMonth.from(
                            transaction.getTransactionDate()
                    );


            budgetRepository
                    .findByAccountIdAndCategoryIdAndMonth(
                            accountId,
                            category.getId(),
                            month
                    )
                    .ifPresent(budget -> {


                        BigDecimal spent =
                                budget.getSpentAmount()
                                        .add(
                                                transaction.getAmount()
                                        );


                        budget.setSpentAmount(spent);


                        budgetRepository.save(budget);



                        // Budget alert 90%

                        BigDecimal percent =
                                spent
                                        .multiply(
                                                BigDecimal.valueOf(100)
                                        )
                                        .divide(
                                                budget.getLimitAmount(),
                                                2,
                                                RoundingMode.HALF_UP
                                        );


                        if(percent.compareTo(
                                BigDecimal.valueOf(90)
                        ) >= 0){


                            Notification notification =
                                    new Notification();


                            notification.setAccount(account);

                            notification.setTitle(
                                    "Budget Alert"
                            );

                            notification.setMessage(
                                    budget.getName()
                                            + " budget reached "
                                            + percent
                                            + "%"
                            );


                            notification.setType(
                                    Notification.NotificationType.BUDGET_ALERT
                            );


                            notificationRepository.save(notification);
                        }

                    });

        }



        // 8. Update Goal Saving

        if(category.getName()
                .equalsIgnoreCase("Saving")){


            goalRepository
                    .findByAccountId(accountId)
                    .stream()

                    .filter(goal ->
                            goal.getStatus()
                                    == Goal.Status.ACTIVE
                    )

                    .findFirst()

                    .ifPresent(goal -> {


                        BigDecimal current =
                                goal.getCurrentAmount()
                                        .add(
                                                transaction.getAmount()
                                        );


                        if(current.compareTo(
                                goal.getTargetAmount()
                        ) >= 0){


                            goal.setCurrentAmount(
                                    goal.getTargetAmount()
                            );


                            goal.setStatus(
                                    Goal.Status.COMPLETED
                            );


                            Notification notification =
                                    new Notification();


                            notification.setAccount(account);

                            notification.setTitle(
                                    "Goal Completed"
                            );

                            notification.setMessage(
                                    goal.getName()
                                            + " completed."
                            );


                            notification.setType(
                                    Notification.NotificationType.GOAL_ALERT
                            );


                            notificationRepository.save(notification);


                        }else{

                            goal.setCurrentAmount(
                                    current
                            );
                        }


                        goalRepository.save(goal);

                    });

        }


        return mapper.toResponse(savedTransaction);
    }
    @Override
    public List<TransactionResponse> findAll() {

        Long accountId = SecurityUtils.getCurrentUserId();

        return transactionRepository
                .findByAccountId(accountId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public TransactionResponse findById(Long id) {

        Long accountId = SecurityUtils.getCurrentUserId();

        Transaction transaction =
                transactionRepository
                        .findByIdAndAccountId(id, accountId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Transaction not found"
                                ));

        return mapper.toResponse(transaction);
    }

    @Override
    @Transactional
    @Audit(
            action = AuditAction.UPDATE,
            entity = "Transaction",
            description = "Transaction Updated"
    )
    public TransactionResponse update(
            Long id,
            TransactionRequest request) {

        Long accountId = SecurityUtils.getCurrentUserId();

        Transaction transaction =
                transactionRepository
                        .findByIdAndAccountId(id, accountId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Transaction not found"
                                ));

        Ledger ledger =
                ledgerRepository
                        .findByIdAndOwnerId(
                                request.getLedgerId(),
                                accountId
                        )
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Ledger not found"
                                ));

        Category category =
                categoryRepository
                        .findByIdAndAccountId(
                                request.getCategoryId(),
                                accountId
                        )
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Category not found"
                                ));

        transaction.setTitle(request.getTitle());
        transaction.setDescription(request.getDescription());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setLedger(ledger);
        transaction.setCategory(category);

        Transaction updated =
                transactionRepository.save(transaction);

        return mapper.toResponse(updated);
    }
    @Override
    @Transactional
    @Audit(
            action = AuditAction.DELETE,
            entity = "Transaction",
            description = "Transaction Deleted"
    )
    public void delete(Long id) {

        Long accountId = SecurityUtils.getCurrentUserId();

        Transaction transaction =
                transactionRepository
                        .findByIdAndAccountId(id, accountId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Transaction not found"
                                ));

        transactionRepository.delete(transaction);
    }

}