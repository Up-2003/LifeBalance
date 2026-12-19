package com.balance.model.service;

import com.balance.dto.admin.*;
import com.balance.dto.account.MemberListItem;
import com.balance.dto.PageResult;


import java.time.YearMonth;
import java.util.List;

public interface AdminSummaryService {
    AdminSummaryDto getSummary();

    List<MonthlyRegistrationDto> getRegistrationChart(YearMonth month);

    List<RoleSummaryDto> getRoleStatistics();

    AccountActivityDto getActivity();

    PageResult<MemberListItem> search(MemberSearch search, int page, int size);
}
