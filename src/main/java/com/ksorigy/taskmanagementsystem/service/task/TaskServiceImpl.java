package com.ksorigy.taskmanagementsystem.service.task;

import com.ksorigy.taskmanagementsystem.dto.task.CreateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.dto.task.TaskResponseDto;
import com.ksorigy.taskmanagementsystem.dto.task.UpdateTaskRequestDto;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.mapper.TaskMapper;
import com.ksorigy.taskmanagementsystem.model.Label;
import com.ksorigy.taskmanagementsystem.model.Project;
import com.ksorigy.taskmanagementsystem.model.Task;
import com.ksorigy.taskmanagementsystem.model.TaskStatus;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.repository.label.LabelRepository;
import com.ksorigy.taskmanagementsystem.repository.project.ProjectRepository;
import com.ksorigy.taskmanagementsystem.repository.task.TaskRepository;
import com.ksorigy.taskmanagementsystem.repository.user.UserRepository;
import com.ksorigy.taskmanagementsystem.security.AccessValidator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final LabelRepository labelRepository;
    private final TaskMapper taskMapper;
    private final AccessValidator accessValidator;

    @Override
    public TaskResponseDto createTask(User user, CreateTaskRequestDto requestDto) {
        Project project = findProjectById(requestDto.getProjectId());
        accessValidator.validateProjectAccess(project, user);

        Task task = taskMapper.toModel(requestDto);
        task.setProject(project);
        task.setStatus(TaskStatus.NOT_STARTED);
        task.setAssignee(findAssignee(requestDto.getAssigneeId()));
        task.setLabels(findLabels(requestDto.getLabelIds()));

        return taskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public Page<TaskResponseDto> getTasksByProjectId(User user,
                                                     Long projectId,
                                                     Pageable pageable) {
        Project project = findProjectById(projectId);
        accessValidator.validateProjectAccess(project, user);

        return taskRepository.findAllByProjectId(projectId, pageable)
                .map(taskMapper::toDto);
    }

    @Override
    public Page<TaskResponseDto> getMyTasks(Long userId, Pageable pageable) {
        return taskRepository.findAllByAssigneeId(userId, pageable)
                .map(taskMapper::toDto);
    }

    @Override
    public TaskResponseDto getTaskById(User user, Long id) {
        Task task = findTaskById(id);
        accessValidator.validateTaskAccess(task, user);

        return taskMapper.toDto(task);
    }

    @Override
    public TaskResponseDto updateTask(User user, Long id, UpdateTaskRequestDto requestDto) {
        Task task = findTaskById(id);
        accessValidator.validateTaskAccess(task, user);
        updateAssignee(task, requestDto.getAssigneeId(), user);

        taskMapper.updateTask(task, requestDto);
        task.setLabels(findLabels(requestDto.getLabelIds()));

        return taskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public void deleteTask(User user, Long id) {
        Task task = findTaskById(id);
        accessValidator.validateProjectAccess(task.getProject(), user);

        taskRepository.delete(task);
    }

    private Project findProjectById(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find project by id: " + projectId));
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find task by id: " + id));
    }

    private void updateAssignee(Task task, Long newAssigneeId, User user) {
        Long currentAssigneeId = task.getAssignee() != null
                ? task.getAssignee().getId()
                : null;
        if (Objects.equals(currentAssigneeId, newAssigneeId)) {
            return;
        }
        if (!accessValidator.isProjectOwner(task.getProject(), user)
                && !accessValidator.isAdmin(user)) {
            throw new AccessDeniedException(
                    "Only project owner or admin can change task assignee");
        }
        task.setAssignee(findAssignee(newAssigneeId));
    }

    private User findAssignee(Long assigneeId) {
        if (assigneeId == null) {
            return null;
        }
        return userRepository.findById(assigneeId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find user by id: " + assigneeId));
    }

    private Set<Label> findLabels(Set<Long> labelIds) {
        if (labelIds == null || labelIds.isEmpty()) {
            return new HashSet<>();
        }
        List<Label> foundLabels = labelRepository.findAllById(labelIds);
        if (foundLabels.size() != labelIds.size()) {
            throw new EntityNotFoundException(
                    "Label/s with id/ids not found: " + labelIds);
        }
        return new HashSet<>(foundLabels);
    }
}
