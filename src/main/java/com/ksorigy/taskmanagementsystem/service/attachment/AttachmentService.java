package com.ksorigy.taskmanagementsystem.service.attachment;

import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDownloadDto;
import com.ksorigy.taskmanagementsystem.dto.attachment.AttachmentDto;
import com.ksorigy.taskmanagementsystem.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface AttachmentService {
    AttachmentDto upload(Long taskId, MultipartFile file, User currentUser);

    Page<AttachmentDto> findAllByTaskId(Long taskId, Pageable pageable, User currentUser);

    AttachmentDownloadDto download(Long id, User currentUser);

    void delete(Long id, User currentUser);
}
