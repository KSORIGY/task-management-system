package com.ksorigy.taskmanagementsystem.service.task;

import com.ksorigy.taskmanagementsystem.dto.task.CreateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.dto.task.TaskResponseDto;
import com.ksorigy.taskmanagementsystem.dto.task.UpdateTaskRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskService {
    TaskResponseDto createTask(CreateTaskRequestDto requestDto);

    Page<TaskResponseDto> getTasksByProjectId(Long projectId, Pageable pageable);

    TaskResponseDto getTaskById(Long id);

    TaskResponseDto updateTask(Long id, UpdateTaskRequestDto requestDto);

    void deleteTask(Long id);
}
