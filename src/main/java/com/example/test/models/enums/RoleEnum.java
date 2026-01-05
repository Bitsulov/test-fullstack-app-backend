package com.example.test.models.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum RoleEnum {

    USER(1, "Пользователь"),

    ADMIN(2, "Администратор");

    private final int number;
    private String name;

    RoleEnum(int number, String name) {
        this.number = number;
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    @JsonValue
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
