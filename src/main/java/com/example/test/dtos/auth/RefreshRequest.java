package com.example.test.dtos.auth;

import jakarta.validation.constraints.NotEmpty;

public class RefreshRequest {
    @NotEmpty(message = "Токен не может быть пустым")
    private String refreshToken;

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
