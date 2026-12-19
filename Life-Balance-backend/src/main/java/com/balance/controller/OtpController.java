package com.balance.controller;

import com.balance.dto.DataModificationResult;
import com.balance.dto.account.OtpConfirmForm;
import com.balance.dto.account.OtpConfirmResult;
import com.balance.model.entity.OtpHistory;
import com.balance.model.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth/otp")
@RequiredArgsConstructor
public class OtpController {
    private final OtpService otpService;

    /**
     * Send OTP
     */
    @PostMapping("/send")
    public DataModificationResult<UUID> send(
            @RequestParam String email,
            @RequestParam OtpHistory.Operation operation) {


        OtpHistory history =
                otpService.sendOtp(
                        email,
                        operation
                );


        return new DataModificationResult<>(
                history.getId()
        );
    }



    /**
     * Verify OTP
     */
    @PostMapping("/verify")
    public OtpConfirmResult verify(
            @RequestBody OtpConfirmForm form) {


        otpService.verifyOtp(
                form.email(),
                form.otp(),
                form.operation()
        );


        return new OtpConfirmResult(
                "OTP verified successfully"
        );
    }

}
