package com.ksorigy.taskmanagementsystem.service.comment;

import com.ksorigy.taskmanagementsystem.dto.comment.CommentResponseDto;
import com.ksorigy.taskmanagementsystem.dto.comment.CreateCommentRequestDto;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.mapper.CommentMapper;
import com.ksorigy.taskmanagementsystem.model.Comment;
import com.ksorigy.taskmanagementsystem.model.Task;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.repository.comment.CommentRepository;
import com.ksorigy.taskmanagementsystem.repository.task.TaskRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final CommentMapper commentMapper;

    @Override
    public CommentResponseDto createComment(CreateCommentRequestDto requestDto, User user) {
        Task task = taskRepository.findById(requestDto.getTaskId())
                .orElseThrow(
                        () -> new EntityNotFoundException(
                                "Can`t find task by id: " + requestDto.getTaskId()
                        )
                );

        Comment comment = commentMapper.toModel(requestDto);
        comment.setTask(task);
        comment.setUser(user);
        comment.setCreatedAt(LocalDateTime.now());

        return commentMapper.toDto(commentRepository.save(comment));
    }

    @Override
    public Page<CommentResponseDto> getCommentsByTaskId(Long taskId, Pageable pageable) {
        if (!taskRepository.existsById(taskId)) {
            throw new EntityNotFoundException("Can`t find task by id: " + taskId);
        }

        return commentRepository.findAllByTaskId(taskId, pageable)
                .map(commentMapper::toDto);
    }

    @Override
    public void deleteComment(Long id, User user) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException(
                                "Can`t find comment by id: " + id
                        )
                );

        boolean isAuthor = comment.getUser().getId().equals(user.getId());
        boolean isAdmin = user.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAuthor && !isAdmin) {
            throw new AccessDeniedException("You don`t have permission to delete this comment");
        }

        commentRepository.delete(comment);
    }
}
