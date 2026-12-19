package com.balance.model.service;

import com.balance.dto.anonymous.output.AuthResult;
import com.balance.model.entity.SocialAccount;
import com.balance.model.entity.enums.Provider;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Service;

public interface OAuthService {


    AuthResult login(Provider provider, String credential, String codeVerifier);
}
