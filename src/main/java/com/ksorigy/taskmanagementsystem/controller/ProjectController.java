package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.project.CreateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.dto.project.ProjectResponseDto;
import com.ksorigy.taskmanagementsystem.dto.project.UpdateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.service.project.ProjectService;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Project management", description = "Endpoints for managing projects")
@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new project",
            description = "Creates a new project")
    public ProjectResponseDto createProject(
            @AuthenticationPrincipal User currentUser,
            @RequestBody @Valid CreateProjectRequestDto requestDto
    ) {
        return projectService.createProject(currentUser.getId(), requestDto);
    }

    @GetMapping
    @Operation(summary = "Get user's projects",
            description = "Retrieves a list of user's projects")
    public Page<ProjectResponseDto> getUserProjects(
            @AuthenticationPrincipal User currentUser,
            Pageable pageable
    ) {
        return projectService.getUserProjects(currentUser.getId(), pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get project details",
            description = "Retrieves details of a specific project by ID")
    public ProjectResponseDto getProjectById(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id
    ) {
        return projectService.getProjectById(currentUser.getId(), id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a project",
            description = "Updates details of an existing project by ID")
    public ProjectResponseDto updateProject(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id,
            @RequestBody @Valid UpdateProjectRequestDto requestDto
    ) {
        return projectService.updateProject(currentUser.getId(), id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a project",
            description = "Soft-deletes a project by ID")
    public void deleteProject(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id
    ) {
        projectService.deleteProject(currentUser.getId(), id);
    }
}
