package com.balance.model.service.impl;

import com.balance.model.entity.OtpHistory;
import com.balance.model.repo.OtpHistoryRepository;
import com.balance.model.service.MailService;
import com.balance.model.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl
        implements OtpService {


    private final OtpHistoryRepository repository;

    private final MailService mailService;


    @Override
    public OtpHistory sendOtp(
            String email,
            OtpHistory.Operation operation) {


        String otp =
                String.valueOf(
                        100000 +
                                new SecureRandom()
                                        .nextInt(900000)
                );


        OtpHistory history =
                new OtpHistory();


        history.setEmail(email);

        history.setOtp(otp);

        history.setOperation(operation);

        history.setSendAt(
                LocalDateTime.now()
        );

        history.setExpiredAt(
                LocalDateTime.now()
                        .plusMinutes(5)
        );


        history.setSend(1);


        repository.save(history);


        mailService.sendOtp(
                email,
                otp
        );


        return history;
    }

    @Override
    public boolean verifyOtp(
            String email,
            String otp,
            OtpHistory.Operation operation) {


        OtpHistory history =
                repository
                        .findTopByEmailAndOperationOrderBySendAtDesc(
                                email,
                                operation
                        )
                        .orElseThrow();


        if(history.getExpiredAt()
                .isBefore(LocalDateTime.now())){

            throw new RuntimeException(
                    "OTP expired"
            );
        }


        if(!history.getOtp()
                .equals(otp)){

            throw new RuntimeException(
                    "Invalid OTP"
            );
        }


        return true;
    }


}

