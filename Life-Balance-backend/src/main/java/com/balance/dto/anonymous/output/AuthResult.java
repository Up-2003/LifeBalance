package com.balance.dto.anonymous.output;


import com.balance.model.entity.Account;
import com.balance.model.entity.enums.Role;

public record AuthResult(
        String name,
        String email,
        Role role,
        String provider,
        String accessToken,
        String refreshToken) {

    public static Builder with(Account account) {
        return new Builder()
                .name(account.getName())
                .email(account.getEmail())
                .role(account.getRole());
    }

    public static class Builder {
        private String name;
        private String email;
        private Role role;
        private String provider;
        private String accessToken;
        private String refreshToken;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder refreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public AuthResult build() {
            return new AuthResult(name, email, role,provider, accessToken, refreshToken);
        }


    }
}
