package com.witdata.common.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {

    String uploadAvatar(MultipartFile avatar, Long userId);

}
