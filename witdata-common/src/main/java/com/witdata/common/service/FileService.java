package com.witdata.common.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

    String uploadAvatar(MultipartFile file, Long id, String path);

    String uploadAvatar(MultipartFile avatar, Long userId);

    String uploadFile(MultipartFile file, String url);

    String uploadCover(MultipartFile cover, Long courseId);
}
