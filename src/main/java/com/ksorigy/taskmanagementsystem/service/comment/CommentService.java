package com.ksorigy.taskmanagementsystem.service.comment;

import com.ksorigy.taskmanagementsystem.dto.comment.CommentResponseDto;
import com.ksorigy.taskmanagementsystem.dto.comment.CreateCommentRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {
    CommentResponseDto createComment(CreateCommentRequestDto requestDto, User user);

    Page<CommentResponseDto> getCommentsByTaskId(Long taskId, User user, Pageable pageable);

    void deleteComment(Long id, User user);
}
