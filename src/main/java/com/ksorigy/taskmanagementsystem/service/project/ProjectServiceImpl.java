package com.ksorigy.taskmanagementsystem.service.project;

import com.ksorigy.taskmanagementsystem.dto.project.CreateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.dto.project.ProjectResponseDto;
import com.ksorigy.taskmanagementsystem.dto.project.UpdateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.mapper.ProjectMapper;
import com.ksorigy.taskmanagementsystem.model.Project;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.repository.project.ProjectRepository;
import com.ksorigy.taskmanagementsystem.repository.user.UserRepository;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;

    @Override
    public ProjectResponseDto createProject(Long ownerId, CreateProjectRequestDto requestDto) {
        validateDates(requestDto.getStartDate(), requestDto.getEndDate());

        User owner = userRepository.findById(ownerId).orElseThrow(
                () -> new EntityNotFoundException("Can't find user by id: " + ownerId)
        );

        Project project = projectMapper.toModel(requestDto);
        project.setOwner(owner);

        return projectMapper.toDto(projectRepository.save(project));
    }

    @Override
    public Page<ProjectResponseDto> getUserProjects(Long ownerId, Pageable pageable) {
        return projectRepository.findAllByOwnerId(ownerId, pageable)
                .map(projectMapper::toDto);
    }

    @Override
    public ProjectResponseDto getProjectById(Long ownerId, Long projectId) {
        Project project = findProjectByIdAndCheckOwner(projectId, ownerId);
        return projectMapper.toDto(project);
    }

    @Override
    public ProjectResponseDto updateProject(Long ownerId,
                                            Long projectId,
                                            UpdateProjectRequestDto requestDto) {
        validateDates(requestDto.getStartDate(), requestDto.getEndDate());

        Project project = findProjectByIdAndCheckOwner(projectId, ownerId);
        projectMapper.updateProject(requestDto, project);

        return projectMapper.toDto(projectRepository.save(project));
    }

    @Override
    public void deleteProject(Long ownerId, Long projectId) {
        Project project = findProjectByIdAndCheckOwner(projectId, ownerId);
        projectRepository.delete(project);
    }

    private Project findProjectByIdAndCheckOwner(Long projectId, Long ownerId) {
        Project project = projectRepository.findById(projectId).orElseThrow(
                () -> new EntityNotFoundException("Can't find project by id: " + projectId)
        );

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new AccessDeniedException(
                    "You do not have permission to access this project");
        }

        return project;
    }

    private void validateDates(LocalDate startDate, LocalDate endDate) {
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
    }
}
