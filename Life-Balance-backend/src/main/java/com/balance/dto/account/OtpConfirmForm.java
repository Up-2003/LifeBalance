package com.balance.dto.account;

import com.balance.model.entity.OtpHistory;

public record OtpConfirmForm(
        String email,
        String otp,
        OtpHistory.Operation operation
){
}
