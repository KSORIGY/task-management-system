package com.ksorigy.taskmanagementsystem.service.project;

import com.ksorigy.taskmanagementsystem.dto.project.CreateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.dto.project.ProjectResponseDto;
import com.ksorigy.taskmanagementsystem.dto.project.UpdateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.mapper.ProjectMapper;
import com.ksorigy.taskmanagementsystem.model.Project;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.repository.project.ProjectRepository;
import com.ksorigy.taskmanagementsystem.security.AccessValidator;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;
    private final AccessValidator accessValidator;

    @Override
    public ProjectResponseDto createProject(User user, CreateProjectRequestDto requestDto) {
        validateDates(requestDto.getStartDate(), requestDto.getEndDate());

        Project project = projectMapper.toModel(requestDto);
        project.setOwner(user);

        return projectMapper.toDto(projectRepository.save(project));
    }

    @Override
    public Page<ProjectResponseDto> getUserProjects(Long ownerId, Pageable pageable) {
        return projectRepository.findAllByOwnerId(ownerId, pageable)
                .map(projectMapper::toDto);
    }

    @Override
    public ProjectResponseDto getProjectById(User user, Long projectId) {
        Project project = findProjectByIdAndCheckAccess(projectId, user);
        return projectMapper.toDto(project);
    }

    @Override
    public ProjectResponseDto updateProject(User user,
                                            Long projectId,
                                            UpdateProjectRequestDto requestDto) {
        validateDates(requestDto.getStartDate(), requestDto.getEndDate());

        Project project = findProjectByIdAndCheckAccess(projectId, user);
        projectMapper.updateProject(requestDto, project);

        return projectMapper.toDto(projectRepository.save(project));
    }

    @Override
    public void deleteProject(User user, Long projectId) {
        Project project = findProjectByIdAndCheckAccess(projectId, user);
        projectRepository.delete(project);
    }

    private Project findProjectByIdAndCheckAccess(Long projectId, User user) {
        Project project = projectRepository.findById(projectId).orElseThrow(
                () -> new EntityNotFoundException("Can't find project by id: " + projectId)
        );

        accessValidator.validateProjectAccess(project, user);
        return project;
    }

    private void validateDates(LocalDate startDate, LocalDate endDate) {
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
    }
}
