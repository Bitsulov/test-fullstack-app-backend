package com.example.test.dtos.task;

import jakarta.validation.constraints.*;

public class TaskRequest {

    @NotBlank(message = "Название не может быть пустым")
    @Size(min = 5, max = 20, message = "Название задачи не может быть короче 5 и длиннее 20 символов")
	private String title;

    @NotBlank(message = "Описание не может быть пустым")
    @Size(min = 30, max = 1000, message = "Описание задачи не может быть короче 30 и длиннее 1000 символов")
	private String description;

	public TaskRequest() {}

	public TaskRequest(String title, String description) {
        this.title = title;
		this.description = description;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
