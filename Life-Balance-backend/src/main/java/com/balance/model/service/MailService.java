package com.balance.model.service;

public interface MailService {
    void sendOtp(
            String email,
            String otp
    );

}
