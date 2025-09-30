package com.SpringSecurity.SpringSecurity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponseDto {

    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("access_token_expiry")
    private int accessTokenExpiry;

    @JsonProperty("token_type")
    private TokenType tokenType;

    @JsonProperty("user_name")
    private String userName;

    // Private constructor to ensure the builder is used
    private AuthResponseDto(Builder builder) {
        this.accessToken = builder.accessToken;
        this.accessTokenExpiry = builder.accessTokenExpiry;
        this.tokenType = builder.tokenType;
        this.userName = builder.userName;
    }

    // Getters
    public String getAccessToken() { return accessToken; }
    public int getAccessTokenExpiry() { return accessTokenExpiry; }
    public TokenType getTokenType() { return tokenType; }
    public String getUserName() { return userName; }

    // Builder class
    public static class Builder {
        private String accessToken;
        private int accessTokenExpiry;
        private TokenType tokenType;
        private String userName;

        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public Builder accessTokenExpiry(int accessTokenExpiry) {
            this.accessTokenExpiry = accessTokenExpiry;
            return this;
        }

        public Builder tokenType(TokenType tokenType) {
            this.tokenType = tokenType;
            return this;
        }

        public Builder userName(String userName) {
            this.userName = userName;
            return this;
        }

        public AuthResponseDto build() {
            return new AuthResponseDto(this);
        }
    }

}