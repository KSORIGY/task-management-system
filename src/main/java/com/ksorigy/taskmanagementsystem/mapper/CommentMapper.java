package com.ksorigy.taskmanagementsystem.mapper;

import com.ksorigy.taskmanagementsystem.dto.comment.CommentResponseDto;
import com.ksorigy.taskmanagementsystem.dto.comment.CreateCommentRequestDto;
import com.ksorigy.taskmanagementsystem.model.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    @Mapping(target = "taskId", source = "task.id")
    @Mapping(target = "userId", source = "user.id")
    CommentResponseDto toDto(Comment comment);

    Comment toModel(CreateCommentRequestDto requestDto);
}
