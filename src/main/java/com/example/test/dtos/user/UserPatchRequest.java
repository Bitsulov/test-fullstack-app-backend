package com.example.test.dtos.user;

import jakarta.validation.constraints.*;

public class UserPatchRequest {

    @Size(max = 10, message = "Имя не может быть длиннее 10 символов")
    String name;

    @Size(max = 20, message = "Фамилия не может быть длиннее 20 символов")
    String surname;

    @Size(max = 25, message = "Отчество не может быть длиннее 25 символов")
    String secondName;

    @Size(max = 20, message = "Username не может быть длиннее 20 символов")
    String username;

    @NotBlank(message = "Почта не может быть пустой")
    String email;

    public UserPatchRequest() {}

    public UserPatchRequest(String name, String surname, String secondName, String username, String email) {
        this.name = name;
        this.surname = surname;
        this.secondName = secondName;
        this.username = username;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
