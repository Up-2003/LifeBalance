package com.balance.dto.admin;

import java.time.YearMonth;

public record MonthlyRegistrationDto(
        YearMonth month,
        long count
) {

}