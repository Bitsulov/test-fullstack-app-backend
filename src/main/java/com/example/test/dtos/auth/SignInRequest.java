package com.example.test.dtos.auth;

import jakarta.validation.constraints.*;

public class SignInRequest {
    @Email
    @NotEmpty(message = "Почта не может быть пустая")
    private String email;

    @NotEmpty
    @Size(min = 6, message = "Пароль не может быть короче 6 символов")
    private String password;

    private SignInRequest() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
