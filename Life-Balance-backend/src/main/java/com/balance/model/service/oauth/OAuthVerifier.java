package com.balance.model.service.oauth;

import com.balance.dto.OAuthUser;

public interface OAuthVerifier {
    OAuthUser verify(String credential);

}
