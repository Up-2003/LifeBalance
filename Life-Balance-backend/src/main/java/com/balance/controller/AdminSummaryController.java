package com.balance.controller;

import com.balance.dto.account.MemberListItem;
import com.balance.dto.admin.*;
import com.balance.model.service.AdminSummaryService;
import com.balance.dto.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminSummaryController {
    private final AdminSummaryService service;



    @GetMapping("/summary/accounts")
    public AdminSummaryDto getSummary(){

        return service.getSummary();

    }

    @GetMapping("/summary/accounts/{month}")
    public List<MonthlyRegistrationDto> getRegistrationChart(
            @PathVariable YearMonth month
    ){

        return service.getRegistrationChart(month);

    }
    @GetMapping("/summary/roles")
    public List<RoleSummaryDto> getRoles(){

        return service.getRoleStatistics();

    }
    @GetMapping("/summary/activity")
    public AccountActivityDto getActivity(){

        return service.getActivity();

    }

    @GetMapping("/members/search")
    PageResult<MemberListItem> search(
            MemberSearch search,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size) {
        return service.search(search, page, size);
    }
}
