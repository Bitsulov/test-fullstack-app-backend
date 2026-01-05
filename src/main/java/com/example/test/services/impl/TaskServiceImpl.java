package com.example.test.services.impl;

import java.util.List;

import com.example.test.dtos.task.*;
import com.example.test.models.entities.User;
import com.example.test.models.enums.RoleEnum;
import com.example.test.repositories.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.test.exceptions.NotFoundException;
import com.example.test.models.entities.Task;
import com.example.test.repositories.TaskRepository;
import com.example.test.services.TaskService;

@Service
public class TaskServiceImpl implements TaskService {
    private static final Logger log = LoggerFactory.getLogger(TaskServiceImpl.class);
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
	private final ModelMapper modelMapper;

	public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository, ModelMapper modelMapper) {
		this.taskRepository = taskRepository;
        this.userRepository = userRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public TaskPageResponse getTasks(Long cursor, int limit) {
        Long actualCursor = cursor == null ? 0L : cursor;

        Pageable pageable = PageRequest.of(0, limit);

        List<TaskResponse> tasksListDTO = taskRepository
                .findByIdGreaterThanOrderByIdAsc(actualCursor, pageable)
                .stream()
                .map(task -> modelMapper.map(task, TaskResponse.class))
                .toList();

        boolean hasNext = tasksListDTO.size() == limit;

        Long nextCursor = hasNext
                ? tasksListDTO.get(tasksListDTO.size() - 1).getId()
                : null;

        return new TaskPageResponse(tasksListDTO, hasNext, nextCursor);
	}

    @Override
    public List<TaskResponse> getMyTasks() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        return taskRepository
                .findByUserOrderByIdDesc(user)
                .stream()
                .map(task -> modelMapper.map(task, TaskResponse.class))
                .toList();
    }

	@Override
	public TaskResponse getTaskById(Long id) {
		Task requiredTask = taskRepository.findById(id)
			.orElseThrow(() -> new NotFoundException("Task with id " + id + " not found"));

		return modelMapper.map(requiredTask, TaskResponse.class);
	}

	@Override
	public TaskResponse addTask(TaskRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails user = (UserDetails) authentication.getPrincipal();

        User taskCreator = userRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

		Task task = new Task();
		task.setTitle(request.getTitle());
		task.setDescription(request.getDescription());
        task.setStatus(false);
        task.setUser(taskCreator);

		Task returnedTask = taskRepository.save(task);

		return modelMapper.map(returnedTask, TaskResponse.class);
	}

	@Override
	public TaskResponse updateTaskById(Long id, TaskRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails user = (UserDetails) authentication.getPrincipal();

        User taskCreator = userRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

		Task requiredTask = taskRepository.findById(id)
			.orElseThrow(() -> new NotFoundException("Task with id " + id + " not found to update"));

        if(!taskCreator.getId().equals(requiredTask.getUser().getId()) && !taskCreator.getRole().getName().equals(RoleEnum.ADMIN)) {
            throw new AccessDeniedException("Updating task do not belong current user");
        }
		
		requiredTask.setTitle(request.getTitle());
		requiredTask.setDescription(request.getDescription());

		Task returnedTask = taskRepository.save(requiredTask);

		return modelMapper.map(returnedTask, TaskResponse.class);
	}

    @Override
    public TaskResponse updateTaskStatusById(Long id, TaskStatusRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails user = (UserDetails) authentication.getPrincipal();

        User taskCreator = userRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        Task task = taskRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Task with id " + id + " not found to update status"));

        if(!taskCreator.getId().equals(task.getUser().getId())) {
            throw new AccessDeniedException("Updating task do not belong current user");
        }

        if(task.getStatus() == request.isStatus()) {
            return modelMapper.map(task, TaskResponse.class);
        }

        task.setStatus(request.isStatus());
        Task returnedTask = taskRepository.save(task);
        return modelMapper.map(returnedTask, TaskResponse.class);
    }

	@Override
	public TaskResponse patchTaskById(Long id, TaskPatchRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails user = (UserDetails) authentication.getPrincipal();

        User taskCreator = userRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        Task requiredTask = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Task with id " + id + " not found to update"));

        if(!taskCreator.getId().equals(requiredTask.getUser().getId()) && !taskCreator.getRole().getName().equals(RoleEnum.ADMIN)) {
            throw new AccessDeniedException("Updating task do not belong current user");
        }

        var name = request.getTitle();
        var description = request.getDescription();
		if(name != null) {
			requiredTask.setTitle(name);
		}
		if(description != null) {
			requiredTask.setDescription(description);
		}

		Task returnedTask = taskRepository.save(requiredTask);

		return modelMapper.map(returnedTask, TaskResponse.class);
	}

	@Override
    @PreAuthorize("hasRole('ADMIN')")
	public List<TaskResponse> clearTasks() {
		taskRepository.deleteAll();
		return List.of();
	}

	@Override
	public void deleteTaskById(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails user = (UserDetails) authentication.getPrincipal();

        System.out.println(user);

        User taskCreator = userRepository.findByEmail(user.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        System.out.println(taskCreator);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found task with id " + id + " to delete"));

        System.out.println(task);

        if(!task.getUser().getId().equals(taskCreator.getId()) && !taskCreator.getRole().getName().equals(RoleEnum.ADMIN)) {
            throw new AccessDeniedException("Deleting task do not belong current user");
        }

		taskRepository.deleteById(id);
	}
}
