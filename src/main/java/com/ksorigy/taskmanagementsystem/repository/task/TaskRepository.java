package com.ksorigy.taskmanagementsystem.repository.task;

import com.ksorigy.taskmanagementsystem.model.Task;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findAllByProjectId(Long projectId, Pageable pageable);

    @EntityGraph(attributePaths = {"labels", "project.owner", "assignee"})
    Optional<Task> findById(Long id);

    Page<Task> findAllByAssigneeId(Long assigneeId, Pageable pageable);
}
