package com.witdata.framework.service.impl;

import com.witdata.common.util.MinioUtils;
import com.witdata.framework.service.ImageService;
import io.minio.ObjectWriteResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {
    private final MinioUtils minioUtils;

    @Override
    public String uploadAvatar(Long userId, String avatar) {
        String url = "/avatar/" + userId;
        ObjectWriteResponse objectWriteResponse = minioUtils.uploadImage("witdata", avatar, url);
        if (ObjectUtils.isEmpty(objectWriteResponse)) {
            return null;
        }
        return minioUtils.getMinioConfiguration().getUrl();
    }

    @Override
    public void uploadImage(MultipartFile image, String url, String name) {
        String fileName = image.getOriginalFilename();
        if (StringUtils.hasLength(name)) {
            fileName =  name;
        }
        ObjectWriteResponse objectWriteResponse = minioUtils.uploadFile(image, url, fileName);
        System.out.println("objectWriteResponse = " + objectWriteResponse);
    }
}
