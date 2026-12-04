package com.ksorigy.taskmanagementsystem.service.project;

import com.ksorigy.taskmanagementsystem.dto.project.CreateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.dto.project.ProjectResponseDto;
import com.ksorigy.taskmanagementsystem.dto.project.UpdateProjectRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {
    ProjectResponseDto createProject(Long ownerId, CreateProjectRequestDto requestDto);

    Page<ProjectResponseDto> getUserProjects(Long ownerId, Pageable pageable);

    ProjectResponseDto getProjectById(Long ownerId, Long projectId);

    ProjectResponseDto updateProject(Long ownerId,
                                     Long projectId,
                                     UpdateProjectRequestDto requestDto
    );

    void deleteProject(Long ownerId, Long projectId);
}
