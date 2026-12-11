package com.ksorigy.taskmanagementsystem.service.task;

import com.ksorigy.taskmanagementsystem.dto.task.CreateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.dto.task.TaskResponseDto;
import com.ksorigy.taskmanagementsystem.dto.task.UpdateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskService {
    TaskResponseDto createTask(User user, CreateTaskRequestDto requestDto);

    Page<TaskResponseDto> getTasksByProjectId(User user, Long projectId, Pageable pageable);

    TaskResponseDto getTaskById(User user, Long id);

    TaskResponseDto updateTask(User user, Long id, UpdateTaskRequestDto requestDto);

    void deleteTask(User user, Long id);

    Page<TaskResponseDto> getMyTasks(Long userId, Pageable pageable);
}
