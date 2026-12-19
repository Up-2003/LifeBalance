package com.balance.mapper;

import com.balance.dto.budget.BudgetResponse;
import com.balance.model.entity.Budget;
import org.springframework.stereotype.Component;


@Component
public class BudgetMapper {


    public BudgetResponse toResponse(Budget budget){


        return BudgetResponse.builder()

                .id(budget.getId())

                .name(budget.getName())


                .limitAmount(
                        budget.getLimitAmount()
                )


                .spentAmount(
                        budget.getSpentAmount()
                )


                .remainingAmount(
                        budget.getLimitAmount()
                                .subtract(
                                        budget.getSpentAmount()
                                )
                )


                .month(
                        budget.getMonth()
                )


                .accountId(
                        budget.getAccount()
                                .getId()
                )


                .categoryId(
                        budget.getCategory()
                                .getId()
                )


                .build();

    }

}

