package com.ksorigy.taskmanagementsystem.dto.attachment;

public record AttachmentDownloadDto(
        String filename,
        byte[] content
) {
}
