package com.balance.dto.admin;

import java.util.List;

public record AdminSummaryDto(
        long totalAccounts,
        long totalMembers,
        long totalAdmins,
        long activeAccounts,
        long disabledAccounts,
        List<MonthlyRegistrationDto> monthlyRegistrations
) {

}