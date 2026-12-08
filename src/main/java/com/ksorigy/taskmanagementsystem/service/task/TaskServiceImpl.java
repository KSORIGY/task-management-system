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
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    @Override
    public TaskResponseDto createTask(CreateTaskRequestDto requestDto) {
        Project project = projectRepository.findById(requestDto.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find project by id: " + requestDto.getProjectId()));

        Task task = taskMapper.toModel(requestDto);
        task.setProject(project);
        task.setStatus(TaskStatus.NOT_STARTED);
        task.setAssignee(findAssignee(requestDto.getAssigneeId()));
        task.setLabels(findLabels(requestDto.getLabelIds()));

        return taskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public Page<TaskResponseDto> getTasksByProjectId(Long projectId, Pageable pageable) {
        if (!projectRepository.existsById(projectId)) {
            throw new EntityNotFoundException("Can't find project by id: " + projectId);
        }
        return taskRepository.findAllByProjectId(projectId, pageable)
                .map(taskMapper::toDto);
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {
        return taskMapper.toDto(findTaskById(id));
    }

    @Override
    public TaskResponseDto updateTask(Long id, UpdateTaskRequestDto requestDto) {
        Task task = findTaskById(id);
        taskMapper.updateTask(task, requestDto);
        task.setAssignee(findAssignee(requestDto.getAssigneeId()));
        task.setLabels(findLabels(requestDto.getLabelIds()));

        return taskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new EntityNotFoundException("Can't find task by id: " + id);
        }
        taskRepository.deleteById(id);
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find task by id: " + id));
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
