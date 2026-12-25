package com.ksorigy.taskmanagementsystem.service.storage;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.DbxException;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.WriteMode;
import com.ksorigy.taskmanagementsystem.exception.FileStorageException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class DropboxStorageService implements FileStorageService {
    private final DbxClientV2 dbxClient;

    @Override
    public String upload(MultipartFile file) {
        String dropboxPath = "/" + UUID.randomUUID() + "_" + file.getOriginalFilename();
        try (InputStream inputStream = file.getInputStream()) {
            FileMetadata metadata = dbxClient.files()
                    .uploadBuilder(dropboxPath)
                    .withMode(WriteMode.ADD)
                    .uploadAndFinish(inputStream);
            return metadata.getId();
        } catch (IOException | DbxException e) {
            throw new FileStorageException(
                    "Can't upload file to Dropbox: " + file.getOriginalFilename(), e);
        }
    }

    @Override
    public byte[] download(String fileId) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                DbxDownloader<FileMetadata> downloader = dbxClient.files().download(fileId)) {
            downloader.download(outputStream);
            return outputStream.toByteArray();
        } catch (IOException | DbxException e) {
            throw new FileStorageException(
                    "Can't download file from Dropbox with id: " + fileId, e);
        }
    }

    @Override
    public void delete(String fileId) {
        try {
            dbxClient.files().deleteV2(fileId);
        } catch (DbxException e) {
            throw new FileStorageException(
                    "Can't delete file from Dropbox with id: " + fileId, e);
        }
    }
}
