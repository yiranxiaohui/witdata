package com.witdata.common.service;

import com.witdata.common.domain.dto.VersionDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface VersionService {

    boolean check(String version);

    void upload(MultipartFile file, String name, String content);

    List<VersionDto> getVersionList();

    VersionDto getLatestVersion();
}
