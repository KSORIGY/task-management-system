package com.ksorigy.taskmanagementsystem.service.storage;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String upload(MultipartFile file);

    byte[] download(String fileId);

    void delete(String fileId);
}
