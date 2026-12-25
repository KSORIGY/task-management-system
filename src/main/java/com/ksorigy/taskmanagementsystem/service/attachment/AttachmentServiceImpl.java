package com.ksorigy.taskmanagementsystem.service.attachment;

import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDownloadDto;
import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDto;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.mapper.AttachmentMapper;
import com.ksorigy.taskmanagementsystem.model.Attachment;
import com.ksorigy.taskmanagementsystem.model.Task;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.repository.attachment.AttachmentRepository;
import com.ksorigy.taskmanagementsystem.repository.task.TaskRepository;
import com.ksorigy.taskmanagementsystem.security.AccessValidator;
import com.ksorigy.taskmanagementsystem.service.storage.FileStorageService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class AttachmentServiceImpl implements AttachmentService {
    private final AttachmentRepository attachmentRepository;
    private final TaskRepository taskRepository;
    private final FileStorageService fileStorageService;
    private final AttachmentMapper attachmentMapper;
    private final AccessValidator accessValidator;

    @Override
    public AttachmentDto upload(Long taskId, MultipartFile file, User currentUser) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File must not be empty");
        }
        Task task = getTask(taskId);
        accessValidator.validateTaskAccess(task, currentUser);

        String dropboxFileId = fileStorageService.upload(file);
        Attachment attachment = new Attachment();
        attachment.setTask(task);
        attachment.setDropboxFileId(dropboxFileId);
        attachment.setFilename(file.getOriginalFilename());
        attachment.setUploadDate(LocalDateTime.now());

        try {
            Attachment savedAttachment = attachmentRepository.save(attachment);
            return attachmentMapper.toDto(savedAttachment);
        } catch (RuntimeException exception) {
            fileStorageService.delete(dropboxFileId);
            throw exception;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AttachmentDto> findAllByTaskId(Long taskId, Pageable pageable, User currentUser) {
        Task task = getTask(taskId);
        accessValidator.validateTaskAccess(task, currentUser);
        return attachmentRepository.findAllByTaskId(taskId, pageable)
                .map(attachmentMapper::toDto);
    }

    @Override
    public AttachmentDownloadDto download(Long id, User currentUser) {
        Attachment attachment = getAttachment(id);
        accessValidator.validateTaskAccess(attachment.getTask(), currentUser);
        byte[] content = fileStorageService.download(attachment.getDropboxFileId());
        return new AttachmentDownloadDto(attachment.getFilename(), content);
    }

    @Override
    public void delete(Long id, User currentUser) {
        Attachment attachment = getAttachment(id);
        accessValidator.validateTaskAccess(attachment.getTask(), currentUser);
        fileStorageService.delete(attachment.getDropboxFileId());
        attachmentRepository.deleteById(id);
    }

    private Task getTask(Long taskId) {
        return taskRepository.findById(taskId).orElseThrow(
                () -> new EntityNotFoundException("Can't find task with id: " + taskId)
        );
    }

    private Attachment getAttachment(Long id) {
        return attachmentRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Can't find attachment with id: " + id)
        );
    }
}
