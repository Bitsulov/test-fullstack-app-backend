package com.example.test.dtos.task;

import com.example.test.dtos.user.UserResponse;

public class TaskResponse {
	private Long id;
	private String title;
	private String description;
    private boolean status;
    private UserResponse user;

	public TaskResponse() {}

	public TaskResponse(Long id, String title, String description, boolean status, UserResponse user) {
		this.id = id;
		this.title = title;
		this.description = description;
        this.status = status;
        this.user = user;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public UserResponse getUser() {
        return user;
    }

    public void setUser(UserResponse user) {
        this.user = user;
    }
}
