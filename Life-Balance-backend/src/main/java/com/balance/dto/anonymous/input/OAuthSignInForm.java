package com.balance.dto.anonymous.input;

import com.balance.model.entity.SocialAccount;
import com.balance.model.entity.enums.Provider;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record OAuthSignInForm(
        @NotNull(message = "Provider is required")
        Provider provider,

        @NotBlank(message = "Credential is required")
        String credential,

        String codeVerifier,
        String code,

        String idToken

) {}

