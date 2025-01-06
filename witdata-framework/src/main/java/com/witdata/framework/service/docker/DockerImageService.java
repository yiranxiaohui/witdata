package com.witdata.framework.service.docker;

import com.witdata.framework.domain.docker.DockerImage;

import java.util.List;

public interface DockerImageService {


    List<DockerImage> getImageList(Long instanceId);
}
