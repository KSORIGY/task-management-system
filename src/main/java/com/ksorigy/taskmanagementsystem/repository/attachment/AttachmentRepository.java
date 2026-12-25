package com.ksorigy.taskmanagementsystem.repository.attachment;

import com.ksorigy.taskmanagementsystem.model.Attachment;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
    Page<Attachment> findAllByTaskId(Long taskId, Pageable pageable);

    @EntityGraph(attributePaths = {"task", "task.project", "task.project.owner", "task.assignee"})
    Optional<Attachment> findById(Long id);

}
