package com.balance.model.service;

import com.balance.model.entity.OtpHistory;

public interface OtpService {
    OtpHistory sendOtp(
            String email,
            OtpHistory.Operation operation
    );


    boolean verifyOtp(
            String email,
            String otp,
            OtpHistory.Operation operation
    );
}
