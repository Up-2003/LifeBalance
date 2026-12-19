package com.balance.model.service.impl;

import com.balance.aop.Audit;
import com.balance.dto.budget.BudgetRequest;
import com.balance.dto.budget.BudgetResponse;
import com.balance.dto.budget.BudgetSummaryResponse;
import com.balance.mapper.BudgetMapper;
import com.balance.model.entity.Account;
import com.balance.model.entity.Budget;
import com.balance.model.entity.Category;
import com.balance.model.entity.enums.AuditAction;
import com.balance.model.repo.AccountRepository;
import com.balance.model.repo.BudgetRepository;

import com.balance.model.repo.CategoryRepository;
import com.balance.model.repo.TransactionRepository;
import com.balance.model.service.BudgetService;
import com.balance.security.SecurityUtils;
import com.balance.utils.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetServiceImpl
        implements BudgetService {


    private final BudgetRepository budgetRepository;
    private final AccountRepository accountRepository;
    private final BudgetMapper budgetMapper;
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;



    @Override
    @Audit(
            action = AuditAction.CREATE,
            entity = "Budget",
            description = "Budget created"
    )
    @Transactional
    public BudgetResponse create(BudgetRequest request){

        Long accountId =
                SecurityUtils.getCurrentUserId();


        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Account not found"
                                )
                        );


        Category category =
                categoryRepository
                        .findByIdAndAccountId(
                                request.getCategoryId(),
                                accountId
                        )
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Category not found"
                                )
                        );


        Budget budget =
                budgetRepository
                        .findByAccountIdAndCategoryIdAndMonth(
                                accountId,
                                request.getCategoryId(),
                                request.getMonth()
                        )
                        .orElse(new Budget());


        budget.setName(
                request.getName()
        );


        budget.setLimitAmount(
                request.getLimitAmount()
        );


        if(budget.getSpentAmount()==null){
            budget.setSpentAmount(
                    BigDecimal.ZERO
            );
        }


        budget.setMonth(
                request.getMonth()
        );


        budget.setAccount(
                account
        );


        budget.setCategory(
                category
        );


        Budget saved =
                budgetRepository.save(budget);


        return budgetMapper.toResponse(saved);
    }

    @Override
    public List<BudgetResponse> findAll(){

        Long userId =
                SecurityUtils.getCurrentUserId();


        return budgetRepository
                .findByAccountId(userId)

                .stream()

                .map(budgetMapper::toResponse)

                .toList();
    }

    @Override
    public BudgetResponse findById(Long id) {

        Long userId = SecurityUtils.getCurrentUserId();

        Budget budget = budgetRepository
                    .findByIdAndAccountId(id, userId)
                .orElseThrow(() ->
                        new BusinessException("Budget not found"));

        return budgetMapper.toResponse(budget);
    }

    @Override
    @Transactional
    public BudgetResponse update(
            Long id,
            BudgetRequest request
    ){

        Long userId =
                SecurityUtils.getCurrentUserId();


        Budget budget =
                budgetRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Budget not found"
                                )
                        );


        boolean duplicate =
                budgetRepository
                        .existsByAccountIdAndCategoryIdAndMonthAndIdNot(
                                userId,
                                request.getCategoryId(),
                                request.getMonth(),
                                id
                        );


        if(duplicate){
            throw new BusinessException(
                    "Budget already exists for this category and month"
            );
        }


        Category category =
                categoryRepository
                        .findByIdAndAccountId(
                                request.getCategoryId(),
                                userId
                        )
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Category not found"
                                )
                        );


        budget.setName(request.getName());

        budget.setLimitAmount(
                request.getLimitAmount()
        );

        budget.setMonth(
                request.getMonth()
        );

        budget.setCategory(category);


        return budgetMapper.toResponse(
                budgetRepository.save(budget)
        );
    }
    @Override
    @Transactional
    public void delete(Long id) {


        Long userId =
                SecurityUtils.getCurrentUserId();


        Budget budget =
                budgetRepository
                        .findByIdAndAccountId(id,userId)
                        .orElseThrow(() ->
                                new BusinessException(
                                        "Budget not found"));


        budgetRepository.delete(budget);

    }

    @Override
    public List<BudgetResponse> currentBudget(){


        Long userId =
                SecurityUtils.getCurrentUserId();


        YearMonth current =
                YearMonth.now();



        return budgetRepository
                .findByAccountIdAndMonth(
                        userId,
                        current
                )

                .stream()

                .map(budgetMapper::toResponse)

                .toList();

    }

    @Override
    public BudgetSummaryResponse summary() {


        Long userId =
                SecurityUtils.getCurrentUserId();


        BigDecimal totalBudget =
                budgetRepository
                        .sumBudgetByAccountId(userId);


        BigDecimal totalSpent =
                transactionRepository
                        .sumExpenseByAccountId(userId);


        if(totalBudget == null)
            totalBudget = BigDecimal.ZERO;


        if(totalSpent == null)
            totalSpent = BigDecimal.ZERO;


        BigDecimal remaining =
                totalBudget.subtract(totalSpent);


        double percentage = 0;


        if(totalBudget.compareTo(BigDecimal.ZERO) > 0){

            percentage =
                    totalSpent
                            .multiply(BigDecimal.valueOf(100))
                            .divide(totalBudget,2,
                                    RoundingMode.HALF_UP)
                            .doubleValue();

        }


        return BudgetSummaryResponse.builder()
                .totalBudget(totalBudget)
                .totalSpent(totalSpent)
                .remaining(remaining)
                .percentageUsed(percentage)
                .build();

    }

}
