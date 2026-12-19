package com.balance.model.service.impl;

import com.balance.model.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailServiceImpl implements MailService {

        private final JavaMailSender sender;
    public MailServiceImpl(
            JavaMailSender sender){

        this.sender = sender;

    }


    @Override
        public void sendOtp(
                String email,
                String otp){


            SimpleMailMessage message =
                    new SimpleMailMessage();


            message.setTo(email);

            message.setSubject(
                    "Balance Management OTP"
            );


            message.setText(
                    "Your OTP is : "
                            + otp
                            + "\nExpires in 5 minutes."
            );


            sender.send(message);

        }

    }
