package com.ksorigy.taskmanagementsystem.dto.project;

import com.ksorigy.taskmanagementsystem.model.ProjectStatus;
import java.time.LocalDate;

public record ProjectResponseDto(
        Long id,
        String name,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        ProjectStatus status,
        Long ownerId
) {

}
