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
import com.ksorigy.taskmanagementsystem.security.AccessValidator;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final CommentMapper commentMapper;
    private final AccessValidator accessValidator;

    @Override
    public CommentResponseDto createComment(CreateCommentRequestDto requestDto, User user) {
        Task task = findTaskById(requestDto.getTaskId());
        accessValidator.validateTaskAccess(task, user);

        Comment comment = commentMapper.toModel(requestDto);
        comment.setTask(task);
        comment.setUser(user);
        comment.setCreatedAt(LocalDateTime.now());

        return commentMapper.toDto(commentRepository.save(comment));
    }

    @Override
    public Page<CommentResponseDto> getCommentsByTaskId(Long taskId,
                                                        User user,
                                                        Pageable pageable) {
        Task task = findTaskById(taskId);
        accessValidator.validateTaskAccess(task, user);

        return commentRepository.findAllByTaskId(taskId, pageable)
                .map(commentMapper::toDto);
    }

    @Override
    public void deleteComment(Long id, User user) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find comment by id: " + id));
        accessValidator.validateCommentDeleteAccess(comment, user);

        commentRepository.delete(comment);
    }

    private Task findTaskById(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find task by id: " + taskId));
    }
}
