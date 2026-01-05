package com.example.test.controller;

import com.example.test.dtos.task.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.test.services.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

	@GetMapping()
	public ResponseEntity<TaskPageResponse> getTasks(@RequestParam Long cursor, @RequestParam int limit) {
        TaskPageResponse response = taskService.getTasks(cursor, limit);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

    @GetMapping("/my")
    public ResponseEntity<List<TaskResponse>> getMyTasks() {
        List<TaskResponse> response = taskService.getMyTasks();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

	@GetMapping("/{id}")
	public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {
		TaskResponse response = taskService.getTaskById(id);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping()
    public ResponseEntity<TaskResponse> addTask(@Valid @RequestBody TaskRequest request) {
        TaskResponse response = taskService.addTask(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

	@PutMapping("/{id}")
	public ResponseEntity<String> updateTaskById(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
		taskService.updateTaskById(id, request);

		return new ResponseEntity<>("Задача успешно изменена", HttpStatus.OK);
	}

    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateTaskStatusById(@PathVariable Long id, @Valid @RequestBody TaskStatusRequest request) {
        taskService.updateTaskStatusById(id, request);

        return new ResponseEntity<>("Задача успешно изменена", HttpStatus.OK);
    }

	@PatchMapping("/{id}")
	public ResponseEntity<String> patchTaskById(@PathVariable Long id, @Valid @RequestBody TaskPatchRequest request) {
		taskService.patchTaskById(id, request);

		return new ResponseEntity<>("Задача успешно изменена", HttpStatus.OK);
	}

	@DeleteMapping()
	public ResponseEntity<String> clearTasks() {
		taskService.clearTasks();

		return new ResponseEntity<>("Все задачи успешно удалены", HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteTaskById(@PathVariable Long id) {
		taskService.deleteTaskById(id);

		return new ResponseEntity<>("Задача удалена", HttpStatus.OK);
	}
}
