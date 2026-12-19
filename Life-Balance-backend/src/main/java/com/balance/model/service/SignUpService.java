package com.balance.model.service;

import com.balance.dto.DataModificationResult;
import com.balance.dto.anonymous.input.SignUpForm;
import com.balance.dto.anonymous.output.SignUpResponse;
import com.balance.model.entity.Account;
import org.springframework.stereotype.Service;

public interface SignUpService {


    Account request(SignUpForm form);
}
