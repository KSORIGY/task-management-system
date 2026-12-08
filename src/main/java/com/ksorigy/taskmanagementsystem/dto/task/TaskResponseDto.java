package com.ksorigy.taskmanagementsystem.dto.task;

import com.ksorigy.taskmanagementsystem.dto.label.LabelResponseDto;
import com.ksorigy.taskmanagementsystem.model.TaskPriority;
import com.ksorigy.taskmanagementsystem.model.TaskStatus;
import java.time.LocalDate;
import java.util.Set;

public record TaskResponseDto(
        Long id,
        String name,
        String description,
        TaskPriority priority,
        TaskStatus status,
        LocalDate dueDate,
        Long projectId,
        Long assigneeId,
        Set<LabelResponseDto> labels
) {
}
