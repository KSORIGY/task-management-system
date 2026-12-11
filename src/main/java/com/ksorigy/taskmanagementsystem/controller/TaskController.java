package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.task.CreateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.dto.task.TaskResponseDto;
import com.ksorigy.taskmanagementsystem.dto.task.UpdateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.service.task.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Task management", description = "Endpoints for managing tasks")
@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new task",
            description = "Create a new task in the project"
    )
    public TaskResponseDto createTask(
            @AuthenticationPrincipal User currentUser,
            @RequestBody @Valid CreateTaskRequestDto requestDto) {
        return taskService.createTask(currentUser, requestDto);
    }

    @GetMapping
    @Operation(
            summary = "Get all tasks for a project",
            description = "Get a paginated list of tasks of the project"
    )
    public Page<TaskResponseDto> getTasksByProjectId(
            @AuthenticationPrincipal User currentUser,
            @RequestParam Long projectId,
            Pageable pageable) {
        return taskService.getTasksByProjectId(currentUser, projectId, pageable);
    }

    @GetMapping("/my")
    @Operation(
            summary = "Get current user's tasks",
            description = "Get a paginated list of tasks of the current user"
    )
    public Page<TaskResponseDto> getMyTasks(
            @AuthenticationPrincipal User currentUser,
            Pageable pageable) {
        return taskService.getMyTasks(currentUser.getId(), pageable);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get task details",
            description = "Get detailed information about a specific task by ID"
    )
    public TaskResponseDto getTaskById(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id) {
        return taskService.getTaskById(currentUser, id);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a task",
            description = "Update an existing task by ID"
    )
    public TaskResponseDto updateTask(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id,
            @RequestBody @Valid UpdateTaskRequestDto requestDto) {
        return taskService.updateTask(currentUser, id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a task",
            description = "Soft delete a task by ID"
    )
    public void deleteTask(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id) {
        taskService.deleteTask(currentUser, id);
    }
}
