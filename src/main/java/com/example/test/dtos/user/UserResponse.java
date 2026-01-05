package com.example.test.dtos.user;

public class UserResponse {
    Long id;
    String name;
    String surname;
    String secondName;
    String username;

    public UserResponse() {}

    public UserResponse(Long id, String name, String surname, String secondName, String username, String password) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.secondName = secondName;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
