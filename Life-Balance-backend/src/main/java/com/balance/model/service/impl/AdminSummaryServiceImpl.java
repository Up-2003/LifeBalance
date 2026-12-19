package com.balance.model.service.impl;

import com.balance.dto.account.MemberListItem;
import com.balance.dto.admin.*;
import com.balance.model.entity.Account;
import com.balance.model.entity.enums.Role;
import com.balance.model.repo.AccountRepository;
import com.balance.model.service.AdminSummaryService;
import com.balance.dto.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminSummaryServiceImpl implements AdminSummaryService {
    private final AccountRepository accountRepository;

    @Override
    public AdminSummaryDto getSummary() {


        long total =
                accountRepository.count();


        long members =
                accountRepository.countByRole(Role.MEMBER);


        long admins =
                accountRepository.countByRole(Role.ADMIN);


        long active =
                accountRepository.countByActiveTrue();


        long disabled =
                accountRepository.countByDisabledTrue();
        LocalDate now = LocalDate.now();

        LocalDateTime start =
                now.withDayOfMonth(1)
                        .atStartOfDay();

        LocalDateTime end =
                now.plusMonths(1)
                        .withDayOfMonth(1)
                        .atStartOfDay();


        List<MonthlyRegistrationDto> monthlyRegistrations =
                accountRepository.findMonthlyRegistration()
                        .stream()
                        .map(data ->
                                new MonthlyRegistrationDto(
                                        YearMonth.of(
                                                ((Number)data[0]).intValue(),
                                                ((Number)data[1]).intValue()
                                        ),
                                        ((Number)data[2]).longValue()
                                )
                        )
                        .toList();
        return new AdminSummaryDto(
                total,
                members,
                admins,
                active,
                disabled,
                monthlyRegistrations
        );
    }

    @Override
    public List<MonthlyRegistrationDto> getRegistrationChart(YearMonth month) {

        return accountRepository
                .findMonthlyRegistration(
                        month.getYear(),
                        month.getMonthValue()
                )
                .stream()
                .map(data ->
                        new MonthlyRegistrationDto(
                                YearMonth.of(
                                        ((Number)data[0]).intValue(),
                                        ((Number)data[1]).intValue()
                                ),
                                ((Number)data[2]).longValue()
                        )
                )
                .toList();
    }

    @Override
    public List<RoleSummaryDto> getRoleStatistics() {
        return accountRepository.findRoleStatistics()
                .stream()
                .map(row ->
                        new RoleSummaryDto(
                                row[0].toString(),
                                (Long)row[1]
                        )
                )
                .toList();    }

    @Override
    public AccountActivityDto getActivity(){


        long active =
                accountRepository.countByActiveTrue();


        long disabled =
                accountRepository.countByDisabledTrue();



        return new AccountActivityDto(
                active,
                disabled
        );

    }

    @Override
    public PageResult<MemberListItem> search(MemberSearch search, int page, int size) {

        Pageable pageable =
                PageRequest.of(page, size);


        Page<Account> result =
                accountRepository.searchMembers(
                        search.getKeyword(),
                        search.getActive(),
                        pageable
                );


        return PageResult.from(
                result,
                MemberListItem::from
        );

        }
}
