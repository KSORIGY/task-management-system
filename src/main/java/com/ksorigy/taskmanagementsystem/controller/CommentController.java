package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.comment.CommentResponseDto;
import com.ksorigy.taskmanagementsystem.dto.comment.CreateCommentRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.service.comment.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Comment management",
        description = "Endpoints for managing comments")
@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new comment",
            description = "Create a new comment for the task"
    )
    public CommentResponseDto createComment(
            @RequestBody @Valid CreateCommentRequestDto requestDto,
            Authentication authentication) {
        User user = (User) authentication.getPrincipal();

        return commentService.createComment(requestDto, user);
    }

    @GetMapping
    @Operation(
            summary = "Get all comments of the task",
            description = "Get a paginated list of comments of the task"
    )
    public Page<CommentResponseDto> getCommentsByTaskId(
            @RequestParam Long taskId, Pageable pageable) {
        return commentService.getCommentsByTaskId(taskId, pageable);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a comment",
            description = "Delete a comment ADMIN or Owner only"
    )
    public void deleteComment(@PathVariable Long id,
                              @AuthenticationPrincipal User user) {
        commentService.deleteComment(id, user);
    }
}
