package com.witdata.common.service.impl;

import com.witdata.common.config.MinioConfiguration;
import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.service.FileService;
import com.witdata.common.util.MinioUtils;

import io.minio.ObjectWriteResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.witdata.common.util.IdUtils;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileServiceImpl implements FileService {
    private final MinioUtils minioUtils;
    private final MinioConfiguration minioConfiguration;

    @Override
    public String uploadAvatar(MultipartFile file, Long id, String path) {
        return "";
    }

    @Override
    public String uploadAvatar(MultipartFile avatar, Long userId) {
        String bucketName = minioConfiguration.getBucketName();
        String type = "";
        if (avatar.getOriginalFilename() != null) {
            String[] split = avatar.getOriginalFilename().split("\\.");
            type = split[split.length - 1];
        }
        String imageName = "/avatar/" + userId + "." + type;
        ObjectWriteResponse objectWriteResponse = minioUtils.uploadFile(bucketName, avatar, imageName, avatar.getContentType());
        if (objectWriteResponse == null) {
            throw new GlobalException(Status.UPLOADERROR);
        }
        return minioConfiguration.getUrl() + imageName;
    }

    @Override
    public String uploadFile(MultipartFile file, String url) {
        String bucketName = minioConfiguration.getBucketName();
        String type = "";
        if (file.getOriginalFilename() != null) {
            String[] split = file.getOriginalFilename().split("\\.");
            type = split[split.length - 1];
        }
        String fileName = url + "." + type;
        ObjectWriteResponse objectWriteResponse = minioUtils.uploadFile(bucketName, file, fileName, file.getContentType());
        if (objectWriteResponse == null) {
            throw new GlobalException(Status.UPLOADERROR);
        }
        return minioConfiguration.getUrl() + fileName;
    }

    @Override
    public String uploadCover(MultipartFile cover) {
        String bucketName = minioConfiguration.getBucketName();
        String type = "";
        if (cover.getOriginalFilename() != null) {
            String[] split = cover.getOriginalFilename().split("\\.");
            type = split[split.length - 1];
        }
        String imageName = "/cover/" + IdUtils.createId() + "." + type;
        ObjectWriteResponse objectWriteResponse = minioUtils.uploadFile(bucketName, cover, imageName, cover.getContentType());
        if (objectWriteResponse == null) {
            throw new GlobalException(Status.UPLOADERROR);
        }
        return minioConfiguration.getUrl() + imageName;
    }
}
