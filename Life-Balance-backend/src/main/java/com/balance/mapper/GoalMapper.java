package com.balance.mapper;


import com.balance.dto.goal.GoalResponse;
import com.balance.model.entity.Goal;

import org.springframework.stereotype.Component;


@Component
public class GoalMapper {



    public GoalResponse toResponse(
            Goal goal){


        return GoalResponse.builder()

                .id(goal.getId())

                .name(goal.getName())

                .targetAmount(
                        goal.getTargetAmount()
                )

                .currentAmount(
                        goal.getCurrentAmount()
                )

                .remainingAmount(
                        goal.getTargetAmount()
                                .subtract(
                                        goal.getCurrentAmount()
                                )
                )

                .targetDate(
                        goal.getTargetDate()
                )

                .status(
                        goal.getStatus()
                )


                .accountId(
                        goal.getAccount().getId()
                )

                .build();

    }

}