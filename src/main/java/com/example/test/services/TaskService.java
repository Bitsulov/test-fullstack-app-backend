package com.example.test.services;

import java.util.List;
import java.util.Map;

import com.example.test.dtos.task.*;

public interface TaskService {

    TaskPageResponse getTasks(Long cursor, int Limit);

    List<TaskResponse> getMyTasks();

	TaskResponse getTaskById(Long id);

	TaskResponse addTask(TaskRequest request);

	TaskResponse updateTaskById(Long id, TaskRequest request);

    TaskResponse updateTaskStatusById(Long id, TaskStatusRequest request);

	TaskResponse patchTaskById(Long id, TaskPatchRequest request);

	List<TaskResponse> clearTasks();

	void deleteTaskById(Long id);
}
