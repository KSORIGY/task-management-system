package com.ksorigy.taskmanagementsystem.service.project;

import com.ksorigy.taskmanagementsystem.dto.project.CreateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.dto.project.ProjectResponseDto;
import com.ksorigy.taskmanagementsystem.dto.project.UpdateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {
    ProjectResponseDto createProject(User user, CreateProjectRequestDto requestDto);

    Page<ProjectResponseDto> getUserProjects(Long ownerId, Pageable pageable);

    ProjectResponseDto getProjectById(User user, Long projectId);

    ProjectResponseDto updateProject(User user,
                                     Long projectId,
                                     UpdateProjectRequestDto requestDto
    );

    void deleteProject(User user, Long projectId);
}
