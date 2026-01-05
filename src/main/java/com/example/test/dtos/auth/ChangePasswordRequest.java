package com.example.test.dtos.auth;

import jakarta.validation.constraints.NotEmpty;

public class ChangePasswordRequest {
    private String oldPassword;
    private String newPassword;

    @NotEmpty(message = "Пароль не может быть пустым")
    public String getOldPassword() {
        return oldPassword;
    }
    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    @NotEmpty(message = "Пароль не может быть пустым")
    public String getNewPassword() {
        return newPassword;
    }
    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
