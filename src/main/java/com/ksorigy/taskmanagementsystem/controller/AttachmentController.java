package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDownloadDto;
import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDto;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.service.attachment.AttachmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "Attachment management", description = "Endpoints for managing attachments")
@RestController
@RequestMapping("/attachments")
@RequiredArgsConstructor
public class AttachmentController {
    private final AttachmentService attachmentService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Upload an attachment",
            description = "Upload a file to Dropbox and attach it to a task"
    )
    public AttachmentDto uploadAttachment(
            @AuthenticationPrincipal User currentUser,
            @RequestParam Long taskId,
            @RequestParam("file") MultipartFile file) {
        return attachmentService.upload(taskId, file, currentUser);
    }

    @GetMapping
    @Operation(
            summary = "Get attachments for a task",
            description = "Get a paginated list of attachments for a specific task"
    )
    public Page<AttachmentDto> getAttachmentsByTaskId(
            @AuthenticationPrincipal User currentUser,
            @RequestParam Long taskId,
            Pageable pageable) {
        return attachmentService.findAllByTaskId(taskId, pageable, currentUser);
    }

    @GetMapping("/{id}/download")
    @Operation(
            summary = "Download an attachment",
            description = "Download an attachment file from Dropbox by ID"
    )
    public ResponseEntity<byte[]> downloadAttachment(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id) {
        AttachmentDownloadDto downloadDto = attachmentService.download(id, currentUser);
        ContentDisposition contentDisposition = ContentDisposition.attachment()
                .filename(downloadDto.filename())
                .build();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition.toString())
                .body(downloadDto.content());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete an attachment",
            description = "Delete an attachment from Dropbox and database"
    )
    public void deleteAttachment(
            @AuthenticationPrincipal User currentUser,
            @PathVariable Long id) {
        attachmentService.delete(id, currentUser);
    }
}
