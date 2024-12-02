package com.witdata.framework.service;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

    String uploadAvatar(Long userId, String avatar);

    void uploadImage(MultipartFile image, String url, String name);
}
