package com.ksorigy.taskmanagementsystem.mapper;

import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDto;
import com.ksorigy.taskmanagementsystem.model.Attachment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AttachmentMapper {
    @Mapping(target = "taskId", source = "task.id")
    AttachmentDto toDto(Attachment attachment);
}
