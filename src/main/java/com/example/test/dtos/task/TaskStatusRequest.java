package com.example.test.dtos.task;

import jakarta.validation.constraints.*;

public class TaskStatusRequest {
    @NotNull(message = "Status is required")
    private boolean status;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
